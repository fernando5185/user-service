package com.ferave.userservice.application.user.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.mapper.UserMapper;
import com.ferave.userservice.application.user.port.in.FindUsersUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.domain.user.User;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserResponseDto;

@Service 
public class FindUsersService implements FindUsersUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final UserMapper userMapper;

    public FindUsersService(UserRepositoryPort userRepositoryPort, UserMapper userMapper) {
        this.userRepositoryPort = userRepositoryPort;
        this.userMapper = userMapper;
    }

    @Override
    public Page<UserResponseDto> users(Pageable pageable) {
        Page<User> users = userRepositoryPort.findAll(pageable);
        return userMapper.toDtoList(users);
    }

    

    

    

}
