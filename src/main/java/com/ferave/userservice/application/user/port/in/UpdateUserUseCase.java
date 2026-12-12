package com.ferave.userservice.application.user.port.in;

import java.util.UUID;

import com.ferave.userservice.adapter.in.rest.dto.user.UserResponseDto;
import com.ferave.userservice.adapter.in.rest.dto.user.UserUpdateDto;

public interface UpdateUserUseCase {

    UserResponseDto updateUser(UserUpdateDto userUpdateDto, UUID id);
    
}
