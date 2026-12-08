package com.ferave.userservice.application.identity.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;
import com.ferave.userservice.application.identity.mapper.KeycloakIdentityMapper;
import com.ferave.userservice.application.identity.port.in.FindIdentitiesUseCase;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;

@Service 
public class FindIdentitiesService implements FindIdentitiesUseCase {

    private final IdentityProviderPort identityProviderPort;
    private final KeycloakIdentityMapper keycloakIdentityMapper;

    public FindIdentitiesService(IdentityProviderPort identityProviderPort, KeycloakIdentityMapper keycloakIdentityMapper) {
        this.identityProviderPort = identityProviderPort;
        this.keycloakIdentityMapper = keycloakIdentityMapper;
    }

    @Override
    public List<UserIdentityResponseDto> identities() {
        // Implement the logic to find all identities
        // This is a placeholder implementation and should be replaced with actual logic
        return null;
    }

}
