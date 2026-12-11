package com.ferave.userservice.application.user.port.in;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserResponseDto;

public interface FindUsersUseCase {
    
    Page<UserResponseDto> users(Pageable pageable);
}
