package com.ferave.userservice.application.user.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;
import com.ferave.userservice.application.user.port.in.DeleteUserUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;
import com.ferave.userservice.domain.user.User;

@Service 
public class DeleteUserService implements DeleteUserUseCase {

    private final UserRepositoryPort repositoryPort;
    private final IdentityProviderPort identityPort; 

    public DeleteUserService(UserRepositoryPort repositoryPort, IdentityProviderPort identityPort) {
        this.repositoryPort = repositoryPort;
        this.identityPort = identityPort;
    }

    @Override
    public void deleteUserById(UUID id) {
        
        User exitsingUser = repositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
                
        identityPort.deleteUserIdentityById(exitsingUser.getKeycloakId());
        repositoryPort.deleteById(exitsingUser.getId());
    }

}
