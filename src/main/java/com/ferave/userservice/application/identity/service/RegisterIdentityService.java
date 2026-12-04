package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.adapter.out.identity.dto.request.UserIdentityRequestDto;
import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;
import com.ferave.userservice.application.identity.port.in.RegisterIdentityUseCase;

@Service 
public class RegisterIdentityService implements RegisterIdentityUseCase {

    @Override
    public UserIdentityResponseDto registerIdentity(UserIdentityRequestDto userIdentityRequest) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'registerIdentity'");
    }

}
