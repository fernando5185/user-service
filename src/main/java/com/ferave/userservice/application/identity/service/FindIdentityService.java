package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;
import com.ferave.userservice.application.identity.port.in.FindIdentityByIdUseCase;

@Service 
public class FindIdentityService implements FindIdentityByIdUseCase {

    @Override
    public UserIdentityResponseDto findIdentityById(String keycloakId) {
        // Implement the logic to find an identity by its Keycloak ID
        // This is a placeholder implementation and should be replaced with actual logic
        return null;
    }

}
