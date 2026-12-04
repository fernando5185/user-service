package com.ferave.userservice.application.user.service;

import java.util.Objects;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ferave.userservice.adapter.in.rest.dto.UserResponseDto;
import com.ferave.userservice.adapter.in.rest.dto.UserUpdateDto;
import com.ferave.userservice.adapter.out.persistence.entity.UserJpaEntity;
import com.ferave.userservice.adapter.out.persistence.mapper.UserMapper;
import com.ferave.userservice.adapter.out.persistence.repository.UserJpaRepository;
import com.ferave.userservice.application.user.port.in.UpdateUserUseCase;
import com.ferave.userservice.domain.exception.EmailAlreadyExistsException;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;
import com.ferave.userservice.domain.exception.UserNameAlreadyExistsException;

@Service 
public class UpdateUserService implements UpdateUserUseCase {

    private final UserJpaRepository springDataUserRepository;
    private final UserMapper userMapper;

    public UpdateUserService(UserJpaRepository springDataUserRepository, UserMapper userMapper) {
        this.springDataUserRepository = springDataUserRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponseDto updateUser(UserUpdateDto userUpdateDto, UUID id) {
        UserJpaEntity existingUser = springDataUserRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));

        validateEmail(userUpdateDto, existingUser);

        validateUserName(userUpdateDto, existingUser);

        userMapper.updateUser(userUpdateDto, existingUser);

        UserJpaEntity updateUser = springDataUserRepository.save(existingUser);

        return userMapper.toDto(updateUser);
    }

    private void validateEmail(UserUpdateDto userUpdateDto, UserJpaEntity existingUser) {
        if (userUpdateDto.email() == null || 
                userUpdateDto.email().equals(existingUser.getEmail())){
            return;
        }

        if (springDataUserRepository.existsByEmailAndIdNot(userUpdateDto.email(), existingUser.getId())) {
            throw new EmailAlreadyExistsException(
                "Email " + userUpdateDto.email() + " already exists"
            );
        }
    }

    private void validateUserName(UserUpdateDto userUpdateDto, UserJpaEntity existingUser) {
        if (userUpdateDto.username() == null || 
            Objects.equals(userUpdateDto.username(), existingUser.getUsername())) {
        return;
        }

        if (springDataUserRepository.existsByUsernameAndIdNot(userUpdateDto.username(), existingUser.getId())) {
            throw new UserNameAlreadyExistsException(
                "Username " + userUpdateDto.username() + " already exists"
            );
        }
    }

}
