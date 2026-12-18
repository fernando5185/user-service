package com.ferave.userservice.application.user.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.exception.UserCreateException;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;
import com.ferave.userservice.application.user.command.RegisterUserCommand;
import com.ferave.userservice.application.user.port.in.RegisterUserUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.application.user.result.UserResult;
import com.ferave.userservice.domain.exception.EmailAlreadyExistsException;
import com.ferave.userservice.domain.exception.UserNameAlreadyExistsException;
import com.ferave.userservice.domain.identity.Identity;
import com.ferave.userservice.domain.user.User;

@Service 
public class RegisterUserService implements RegisterUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final IdentityProviderPort identityProviderPort;

    public RegisterUserService(UserRepositoryPort userRepositoryPort, IdentityProviderPort identityProviderPort) {
        this.userRepositoryPort = userRepositoryPort;
        this.identityProviderPort = identityProviderPort;
    }

    @Override 
    public UserResult register(RegisterUserCommand command) {
        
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

        Identity identity = new Identity(
            command.username(), 
            command.email()
        );

        Identity savedIdentity = 
            identityProviderPort.saveUserIdentity(identity);

        try {

            User user = new User(
                savedIdentity.getId(),
                command.username(),
                command.email()
            );

            User savedUser = userRepositoryPort.save(user);

            return new UserResult(
                savedUser.getId(),
                savedIdentity.getId(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                savedUser.isEnabled()
            );

        } catch (RuntimeException e) {

            try {
            
                identityProviderPort.deleteUserIdentityById(savedIdentity.getId());

            } catch (RuntimeException exception) {
                
                exception.addSuppressed(exception);
            
            }
        
        }
        throw new UserCreateException("Failed to register user");
    
    }
}
