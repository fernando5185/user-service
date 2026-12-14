package com.ferave.userservice.application.user.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.mapper.UserApplicationMapper;
import com.ferave.userservice.application.user.port.in.GetUsersUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.application.user.result.UserResult;
import com.ferave.userservice.domain.user.User;

@Service 
public class GetUsersService implements GetUsersUseCase {

    private final UserRepositoryPort repositoryPort;
    private final UserApplicationMapper mapper;

    public GetUsersService(UserRepositoryPort repositoryPort, UserApplicationMapper mapper) {
        this.repositoryPort = repositoryPort;
        this.mapper = mapper;
    }

    @Override
    public Page<UserResult> getUserById(Pageable pageable) {
        Page<User> users = repositoryPort.findAll(pageable);
        return users.map(mapper::toUserResult);
    }
}
