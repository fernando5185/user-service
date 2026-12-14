package com.ferave.userservice.application.user.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.mapper.UserApplicationMapper;
import com.ferave.userservice.application.user.port.in.GetUserByIdUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.application.user.result.UserResult;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;

@Service 
public class GetUserByIdService implements GetUserByIdUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final UserApplicationMapper mapper;

    public GetUserByIdService(UserRepositoryPort userRepositoryPort, UserApplicationMapper mapper) {
        this.userRepositoryPort = userRepositoryPort;
        this.mapper = mapper;
    }
    
    @Override
    public UserResult findUserById(UUID id) {
        return userRepositoryPort.findById(id)
            .map(mapper::toUserResult)
                .orElseThrow(() -> 
                    new ResourceNotFoundException("User with id "+ id + " not found")
                );
    }

}
