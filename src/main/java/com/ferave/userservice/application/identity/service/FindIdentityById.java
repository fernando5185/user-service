package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.identity.mapper.KeycloakIdentityMapper;
import com.ferave.userservice.application.identity.port.in.FindIdentityByIdUseCase;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;
import com.ferave.userservice.infrastructure.adapter.out.identity.dto.response.IdentityResponseDto;
import com.ferave.userservice.infrastructure.adapter.out.identity.keycloak.exceptions.IdentityNotFoundException;

@Service
public class FindIdentityById implements FindIdentityByIdUseCase {

    private final IdentityProviderPort identityProviderPort;
    private final KeycloakIdentityMapper keycloakIdentityMapper;

    public FindIdentityById(IdentityProviderPort identityProviderPort, KeycloakIdentityMapper keycloakIdentityMapper) {
        this.identityProviderPort = identityProviderPort;
        this.keycloakIdentityMapper = keycloakIdentityMapper;
    }

    @Override
    public IdentityResponseDto getUserIdentityById(String keycloakId) {
        return identityProviderPort.findUserIdentityById(keycloakId)
                .map(keycloakIdentityMapper::toDto)
                .orElseThrow(() -> new IdentityNotFoundException("User identity not found for keycloakId: " + keycloakId));
    }

}
