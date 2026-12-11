package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.identity.mapper.KeycloakIdentityMapper;
import com.ferave.userservice.application.identity.port.in.RegisterIdentityUseCase;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;
import com.ferave.userservice.domain.identity.Identity;
import com.ferave.userservice.infrastructure.adapter.out.identity.dto.request.IdentityRequestDto;
import com.ferave.userservice.infrastructure.adapter.out.identity.dto.response.IdentityResponseDto;

@Service 
public class RegisterIdentityService implements RegisterIdentityUseCase {

    private final IdentityProviderPort identityProviderPort;
    private final KeycloakIdentityMapper keycloakIdentityMapper;

    public RegisterIdentityService(IdentityProviderPort identityProviderPort, KeycloakIdentityMapper keycloakIdentityMapper) {
        this.identityProviderPort = identityProviderPort;
        this.keycloakIdentityMapper = keycloakIdentityMapper;
    }

    @Override
    public IdentityResponseDto registerIdentity(IdentityRequestDto userIdentityRequest) {
        Identity identity = keycloakIdentityMapper.toEntity(userIdentityRequest);
        Identity savedIdentity = identityProviderPort.saveUserIdentity(identity);
        return keycloakIdentityMapper.toDto(savedIdentity);
    }

}
