package com.ferave.userservice.application.user.port.in;

import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserRequestDto;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserResponseDto;

public interface RegisterUserUseCase {

    UserResponseDto register(UserRequestDto userRequestDto);
    
}
