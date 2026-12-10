package com.ferave.userservice.application.identity.port.out;

import com.ferave.userservice.adapter.out.identity.dto.request.UserIdentityRequestDto;
import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;

public interface IdentityProviderPort {

    UserIdentityResponseDto saveUserIdentity(UserIdentityRequestDto userIdentityRequest);

    UserIdentityResponseDto findUserIdentityById(String keycloakId);

    void deleteUserIdentityById(String keycloakId);
}
