package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.identity.port.in.DeleteIdentityUseCase;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;

@Service 
public class DeleteIdentityService implements DeleteIdentityUseCase {

    private final IdentityProviderPort identityProviderPort;

    public DeleteIdentityService(IdentityProviderPort identityProviderPort) {
        this.identityProviderPort = identityProviderPort;
    }
    
    @Override
    public void deleteIdentityById(String keycloakId) {
        identityProviderPort.deleteUserIdentityById(keycloakId);
    }

}
