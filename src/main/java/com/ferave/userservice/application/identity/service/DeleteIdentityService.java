package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.identity.port.in.DeleteIdentityUseCase;

@Service 
public class DeleteIdentityService implements DeleteIdentityUseCase {

    @Override
    public void deleteIdentityById(String keycloakId) {
        // Implement the logic to delete an identity by its Keycloak ID
        // This is a placeholder implementation and should be replaced with actual logic
    }

}
