package com.ferave.userservice.application.user.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ferave.userservice.adapter.in.rest.dto.UserResponseDto;
import com.ferave.userservice.adapter.out.persistence.mapper.UserMapper;
import com.ferave.userservice.adapter.out.persistence.repository.UserJpaRepository;
import com.ferave.userservice.application.user.port.in.FindUserUseCase;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;

@Service 
public class FindUserService implements FindUserUseCase {

    private final UserJpaRepository springDataUserRepository;
    private final UserMapper userMapper;

    public FindUserService(UserJpaRepository springDataUserRepository, UserMapper userMapper) {
        this.springDataUserRepository = springDataUserRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponseDto findUserById(UUID id) {
        return springDataUserRepository.findById(id).map(userMapper::toDto)
            .orElseThrow(() -> 
                new ResourceNotFoundException("User with id "+ id + " not found")
            );
    }

}
