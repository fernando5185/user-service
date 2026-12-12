package com.ferave.userservice.application.identity.port.in;

import com.ferave.userservice.application.identity.command.RegisterIdentityCommand;
import com.ferave.userservice.application.identity.result.RegisterIdentityResult;

public interface RegisterIdentityUseCase {

    RegisterIdentityResult registerIdentity(RegisterIdentityCommand command);

}
