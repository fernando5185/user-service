package com.ferave.userservice.application.user.port.in;

import java.util.UUID;

import com.ferave.userservice.application.user.result.UserResult;

public interface GetUserByIdUseCase {

    UserResult findUserById(UUID id);
    
}
