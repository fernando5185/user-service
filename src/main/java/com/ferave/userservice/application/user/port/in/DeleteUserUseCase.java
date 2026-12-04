package com.ferave.userservice.application.user.port.in;

import java.util.UUID;

public interface DeleteUserUseCase {

    void deleteUserById(UUID id);
    
}
