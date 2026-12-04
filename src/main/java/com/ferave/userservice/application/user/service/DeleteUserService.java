package com.ferave.userservice.application.user.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ferave.userservice.adapter.out.persistence.entity.UserJpaEntity;
import com.ferave.userservice.adapter.out.persistence.repository.UserJpaRepository;
import com.ferave.userservice.application.user.port.in.DeleteUserUseCase;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;

@Service 
public class DeleteUserService implements DeleteUserUseCase {

    private final UserJpaRepository springDataUserRepository;

    public DeleteUserService(UserJpaRepository springDataUserRepository) {
        this.springDataUserRepository = springDataUserRepository;
    }

    @Override
    public void deleteUserById(UUID id) {
        UserJpaEntity exitsingUser = springDataUserRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
        springDataUserRepository
            .delete(exitsingUser);
    }

}
