package com.ferave.userservice.application.identity.port.in;

import com.ferave.userservice.infrastructure.adapter.out.identity.dto.response.IdentityResponseDto;

public interface FindIdentityByIdUseCase {

    IdentityResponseDto getUserIdentityById(String keycloakId);

}
