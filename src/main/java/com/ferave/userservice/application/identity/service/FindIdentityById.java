package com.ferave.userservice.application.identity.service;

import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;
import com.ferave.userservice.application.identity.port.in.FindIdentityByIdUseCase;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;

public class FindIdentityById implements FindIdentityByIdUseCase {

    private final IdentityProviderPort identityProviderPort;

    public FindIdentityById(IdentityProviderPort identityProviderPort) {
        this.identityProviderPort = identityProviderPort;
    }

    @Override
    public UserIdentityResponseDto getUserIdentityById(String keycloakId) {
        return identityProviderPort.findUserIdentityById(keycloakId);
    }

}
