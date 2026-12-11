package com.ferave.userservice.application.user.port.in;

import java.util.UUID;

import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserResponseDto;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserUpdateDto;

public interface UpdateUserUseCase {

    UserResponseDto updateUser(UserUpdateDto userUpdateDto, UUID id);
    
}
