package com.ferave.userservice.application.identity.port.in;

import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;

public interface FindIdentityByIdUseCase {

    UserIdentityResponseDto getUserIdentityById(String keycloakId);

}
