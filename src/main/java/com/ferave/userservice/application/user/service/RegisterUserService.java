package com.ferave.userservice.application.user.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.mapper.UserMapper;
import com.ferave.userservice.application.user.port.in.RegisterUserUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.domain.exception.EmailAlreadyExistsException;
import com.ferave.userservice.domain.exception.UserNameAlreadyExistsException;
import com.ferave.userservice.domain.user.User;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserRequestDto;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserResponseDto;

import jakarta.transaction.Transactional;

@Service 
public class RegisterUserService implements RegisterUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final UserMapper userMapper;

    public RegisterUserService(UserRepositoryPort userRepositoryPort, UserMapper userMapper) {
        this.userRepositoryPort = userRepositoryPort;
        this.userMapper = userMapper;
    }

    @Override
    @Transactional 
    public UserResponseDto register(UserRequestDto userRequestDto) {
        if (userRepositoryPort.existsByEmail(userRequestDto.email())) {
            throw new EmailAlreadyExistsException(
                "Email already exists"
            );
        }

        if (userRepositoryPort.existsByUsername(userRequestDto.username())) {
            throw new UserNameAlreadyExistsException(
                "Username already exists"
            );
        }

        User user = userMapper.toEntity(userRequestDto);

        User savedUserEntity = userRepositoryPort.save(user);
        
        return userMapper.toDto(savedUserEntity);
    }
}
