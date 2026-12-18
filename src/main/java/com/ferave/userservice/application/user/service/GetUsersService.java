package com.ferave.userservice.application.user.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.common.PageQuery;
import com.ferave.userservice.application.user.common.PageResult;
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
    public PageResult<UserResult> getUsers(PageQuery pageQuery) {
        PageResult<User> findAll = repositoryPort.findAll(pageQuery);
        
        return new PageResult<>(

            findAll.content().stream().map(mapper::toUserResult).toList(),
            findAll.page(),
            findAll.size(),
            findAll.totalElements(),
            findAll.totalPages()
        
        );
    }
}
