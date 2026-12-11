package com.ferave.userservice.application.user.port.in;

import com.ferave.userservice.application.user.command.RegisterUserCommand;
import com.ferave.userservice.application.user.result.RegisterUserResult;

public interface RegisterUserUseCase {

    RegisterUserResult register(RegisterUserCommand command);
    
}
