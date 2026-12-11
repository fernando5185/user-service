package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.identity.port.in.DeleteIdentityUseCase;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;
import com.ferave.userservice.infrastructure.adapter.out.identity.keycloak.exceptions.IdentityNotFoundException;

@Service 
public class DeleteIdentityService implements DeleteIdentityUseCase {

    private final IdentityProviderPort identityProviderPort;

    public DeleteIdentityService(IdentityProviderPort identityProviderPort) {
        this.identityProviderPort = identityProviderPort;
    }
    
    @Override
    public void deleteIdentityById(String keycloakId) {
        if (!identityProviderPort.isUserIdentityDeleted(keycloakId)) {
            throw new IdentityNotFoundException("Failed to delete user identity with ID: " + keycloakId);
        }
        identityProviderPort.deleteUserIdentityById(keycloakId);
    }

}
