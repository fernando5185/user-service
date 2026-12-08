package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.identity.mapper.KeycloakIdentityMapper;
import com.ferave.userservice.application.identity.port.in.DeleteIdentityUseCase;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;

@Service 
public class DeleteIdentityService implements DeleteIdentityUseCase {

    private final IdentityProviderPort identityProviderPort;
    private final KeycloakIdentityMapper keycloakIdentityMapper;

    public DeleteIdentityService(IdentityProviderPort identityProviderPort, KeycloakIdentityMapper keycloakIdentityMapper) {
        this.identityProviderPort = identityProviderPort;
        this.keycloakIdentityMapper = keycloakIdentityMapper;
    }
    
    @Override
    public void deleteIdentityById(String keycloakId) {
        // Implement the logic to delete an identity by its Keycloak ID
        // This is a placeholder implementation and should be replaced with actual logic
    }

}
