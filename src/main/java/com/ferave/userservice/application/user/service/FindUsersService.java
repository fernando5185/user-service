package com.ferave.userservice.application.user.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ferave.userservice.adapter.in.rest.dto.UserResponseDto;
import com.ferave.userservice.adapter.out.persistence.entity.UserJpaEntity;
import com.ferave.userservice.adapter.out.persistence.mapper.UserMapper;
import com.ferave.userservice.adapter.out.persistence.repository.UserJpaRepository;
import com.ferave.userservice.application.user.port.in.FindUsersUseCase;

@Service 
public class FindUsersService implements FindUsersUseCase {

    private final UserJpaRepository springDataUserRepository;
    private final UserMapper userMapper;

    public FindUsersService(UserJpaRepository springDataUserRepository, UserMapper userMapper) {
        this.springDataUserRepository = springDataUserRepository;
        this.userMapper = userMapper;
    }

    @Override
    public Page<UserResponseDto> users(Pageable pageable) {
        Page<UserJpaEntity> findUsers = springDataUserRepository.findAll(pageable);
        return userMapper
            .toDtoList(findUsers); 
    }

    

}
