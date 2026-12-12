package com.ferave.userservice.application.identity.port.in;

import com.ferave.userservice.adapter.in.rest.dto.identity.IdentityResponseDto;

public interface FindIdentityByIdUseCase {

    IdentityResponseDto getUserIdentityById(String keycloakId);

}
