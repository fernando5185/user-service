package com.ferave.userservice.application.user.port.in;

import com.ferave.userservice.application.user.command.RegisterUserCommand;
import com.ferave.userservice.application.user.result.UserResult;

public interface RegisterUserUseCase {

    UserResult register(RegisterUserCommand command);
    
}
