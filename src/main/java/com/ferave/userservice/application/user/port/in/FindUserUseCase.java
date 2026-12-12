package com.ferave.userservice.application.user.port.in;

import java.util.UUID;

import com.ferave.userservice.adapter.in.rest.dto.user.UserResponseDto;

public interface FindUserUseCase {

    UserResponseDto findUserById(UUID id);
    
}
