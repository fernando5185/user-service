package com.ferave.userservice.application.user.port.in;

import java.util.UUID;

import com.ferave.userservice.application.user.command.UpdateUserCommand;
import com.ferave.userservice.application.user.result.UserResult;

public interface UpdateUserUseCase {

    UserResult updateUser(UUID id, UpdateUserCommand command);
    
}
