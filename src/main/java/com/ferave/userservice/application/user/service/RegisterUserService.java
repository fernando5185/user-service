package com.ferave.userservice.application.user.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.command.RegisterUserCommand;
import com.ferave.userservice.application.user.port.in.RegisterUserUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.application.user.result.RegisterUserResult;
import com.ferave.userservice.domain.exception.EmailAlreadyExistsException;
import com.ferave.userservice.domain.exception.UserNameAlreadyExistsException;
import com.ferave.userservice.domain.user.User;

import jakarta.transaction.Transactional;

@Service 
public class RegisterUserService implements RegisterUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public RegisterUserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    @Transactional 
    public RegisterUserResult register(RegisterUserCommand command) {
        
        if (userRepositoryPort.existsByEmail(command.email())) {
            throw new EmailAlreadyExistsException(
                "Email already exists"
            );
        }

        if (userRepositoryPort.existsByUsername(command.username())) {
            throw new UserNameAlreadyExistsException(
                "Username already exists"
            );
        }

        User user = User.register(
            command.username()
            , command.email()
        );

        User savedUser = userRepositoryPort.save(user);

        return new RegisterUserResult(
            savedUser.getId(),
            savedUser.getUsername(),
            savedUser.getEmail(),
            savedUser.isEnabled()
        );
    
    }
}
