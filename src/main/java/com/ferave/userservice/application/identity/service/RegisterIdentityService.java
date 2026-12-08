package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.adapter.out.identity.dto.request.UserIdentityRequestDto;
import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;
import com.ferave.userservice.application.identity.mapper.KeycloakIdentityMapper;
import com.ferave.userservice.application.identity.port.in.RegisterIdentityUseCase;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;

@Service 
public class RegisterIdentityService implements RegisterIdentityUseCase {

    private final IdentityProviderPort identityProviderPort;
    private final KeycloakIdentityMapper keycloakIdentityMapper;

    public RegisterIdentityService(
        IdentityProviderPort identityProviderPort,
        KeycloakIdentityMapper keycloakIdentityMapper
    ) {
        this.identityProviderPort = identityProviderPort;
        this.keycloakIdentityMapper = keycloakIdentityMapper;
    }

    @Override
    public UserIdentityResponseDto registerIdentity(UserIdentityRequestDto userIdentityRequest) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'registerIdentity'");
    }

}
