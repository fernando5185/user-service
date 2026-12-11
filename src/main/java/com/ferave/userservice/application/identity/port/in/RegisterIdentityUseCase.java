package com.ferave.userservice.application.identity.port.in;

import com.ferave.userservice.adapter.out.identity.dto.request.IdentityRequestDto;
import com.ferave.userservice.adapter.out.identity.dto.response.IdentityResponseDto;

public interface RegisterIdentityUseCase {

    IdentityResponseDto registerIdentity(IdentityRequestDto userIdentityRequest);

}
