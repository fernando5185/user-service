package com.ferave.userservice.application.identity.port.in;

import java.util.List;

import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;

public interface FindIdentitiesUseCase {

    List<UserIdentityResponseDto> identities();

}
