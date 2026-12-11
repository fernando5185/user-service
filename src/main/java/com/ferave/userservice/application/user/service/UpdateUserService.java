package com.ferave.userservice.application.user.service;

import java.util.Objects;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.mapper.UserMapper;
import com.ferave.userservice.application.user.port.in.UpdateUserUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.domain.exception.EmailAlreadyExistsException;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;
import com.ferave.userservice.domain.exception.UserNameAlreadyExistsException;
import com.ferave.userservice.domain.user.User;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserResponseDto;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserUpdateDto;

@Service 
public class UpdateUserService implements UpdateUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final UserMapper userMapper;

    public UpdateUserService(UserRepositoryPort userRepositoryPort, UserMapper userMapper) {
        this.userRepositoryPort = userRepositoryPort;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponseDto updateUser(UserUpdateDto userUpdateDto, UUID id) {
        User existingUser = userRepositoryPort.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));

        validateEmail(userUpdateDto, existingUser);

        validateUserName(userUpdateDto, existingUser);

        userMapper.updateUser(userUpdateDto, existingUser);

        User updateUser = userRepositoryPort.save(existingUser);

        return userMapper.toDto(updateUser);
    }

    private void validateEmail(UserUpdateDto userUpdateDto, User existingUser) {
        if (userUpdateDto.email() == null || 
                userUpdateDto.email().equals(existingUser.getEmail())){
            return;
        }

        if (userRepositoryPort.existsByEmailAndIdNot(userUpdateDto.email(), existingUser.getId())) {
            throw new EmailAlreadyExistsException(
                "Email " + userUpdateDto.email() + " already exists"
            );
        }
    }

    private void validateUserName(UserUpdateDto userUpdateDto, User existingUser) {
        if (userUpdateDto.username() == null || 
            Objects.equals(userUpdateDto.username(), existingUser.getUsername())) {
        return;
        }

        if (userRepositoryPort.existsByEmailAndIdNot(userUpdateDto.username(), existingUser.getId())) {
            throw new UserNameAlreadyExistsException(
                "Username " + userUpdateDto.username() + " already exists"
            );
        }
    }

}
