package com.ferave.userservice.application.user.port.in;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ferave.userservice.adapter.in.rest.dto.user.UserResponseDto;

public interface FindUsersUseCase {
    
    Page<UserResponseDto> users(Pageable pageable);
}
