package com.ferave.userservice.application.identity.port.out;

import java.util.List;

import com.ferave.userservice.adapter.out.identity.dto.request.UserIdentityRequestDto;
import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;

public interface IdentityProviderPort {

    UserIdentityResponseDto saveUserIdentity(UserIdentityRequestDto userIdentityRequest);

    List<UserIdentityResponseDto> usersIdentity();

    UserIdentityResponseDto getUserIdentityById(String keycloakId);

    void deleteUserIdentityById(String keycloakId);
}
