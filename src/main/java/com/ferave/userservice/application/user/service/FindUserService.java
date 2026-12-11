package com.ferave.userservice.application.user.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.mapper.UserMapper;
import com.ferave.userservice.application.user.port.in.FindUserUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserResponseDto;

@Service 
public class FindUserService implements FindUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final UserMapper userMapper;

    public FindUserService(UserRepositoryPort userRepositoryPort, UserMapper userMapper) {
        this.userRepositoryPort = userRepositoryPort;
        this.userMapper = userMapper;
    }    
    @Override
    public UserResponseDto findUserById(UUID id) {
        return userRepositoryPort.findById(id).map(userMapper::toDto)
            .orElseThrow(() -> 
                new ResourceNotFoundException("User with id "+ id + " not found")
            );
    }

}
