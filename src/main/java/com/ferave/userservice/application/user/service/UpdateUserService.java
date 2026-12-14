package com.ferave.userservice.application.user.service;

import java.util.Objects;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.command.UpdateUserCommand;
import com.ferave.userservice.application.user.mapper.UserApplicationMapper;
import com.ferave.userservice.application.user.port.in.UpdateUserUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.application.user.result.UserResult;
import com.ferave.userservice.domain.exception.EmailAlreadyExistsException;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;
import com.ferave.userservice.domain.exception.UserNameAlreadyExistsException;
import com.ferave.userservice.domain.user.User;

@Service 
public class UpdateUserService implements UpdateUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final UserApplicationMapper mapper;

    public UpdateUserService(UserRepositoryPort userRepositoryPort, UserApplicationMapper mapper) {
        this.userRepositoryPort = userRepositoryPort;
        this.mapper = mapper;
    }

    @Override
    public UserResult updateUser(UUID id, UpdateUserCommand updateCommand) {
        User existingUser = userRepositoryPort.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));

        validateEmail(updateCommand, existingUser);

        validateUserName(updateCommand, existingUser);

        mapper.updateUser(updateCommand, existingUser);

        User updateUser = userRepositoryPort.save(existingUser);

        return mapper.toUserResult(updateUser);
    }

    private void validateEmail(UpdateUserCommand userUpdateDto, User existingUser) {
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

    private void validateUserName(UpdateUserCommand userUpdateDto, User existingUser) {
        if (userUpdateDto.username() == null || 
            Objects.equals(userUpdateDto.username(), existingUser.getUsername())) {
        return;
        }

        if (userRepositoryPort.existsByUsernameAndIdNot(userUpdateDto.username(), existingUser.getId())) {
            throw new UserNameAlreadyExistsException(
                "Username " + userUpdateDto.username() + " already exists"
            );
        }
    }

}
