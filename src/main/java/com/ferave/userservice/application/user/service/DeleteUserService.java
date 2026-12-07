package com.ferave.userservice.application.user.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.user.port.in.DeleteUserUseCase;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;
import com.ferave.userservice.domain.model.User;

@Service 
public class DeleteUserService implements DeleteUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public DeleteUserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public void deleteUserById(UUID id) {
        User exitsingUser = userRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        userRepositoryPort.deleteById(exitsingUser.getId());
    }

}
