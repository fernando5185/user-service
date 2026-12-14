package com.ferave.userservice.adapter.out.persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.ferave.userservice.adapter.out.persistence.entity.UserJpaEntity;
import com.ferave.userservice.adapter.out.persistence.mapper.UserPersistenceMapper;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.domain.user.User;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;
    private final UserPersistenceMapper userPersistenceMapper;

    @Override
    public User save(User user) {

        UserJpaEntity entity =
                userPersistenceMapper.toJpaEntity(user);

        UserJpaEntity savedEntity =
                userJpaRepository.save(entity);

        return userPersistenceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<User> findById(UUID id) {

        return userJpaRepository.findById(id)
                .map(userPersistenceMapper::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        userJpaRepository.deleteById(id);
    }

    @Override
    public Page<User> findAll(Pageable pageable) {
        return userJpaRepository.findAll(pageable)
                .map(userPersistenceMapper::toDomain);
    }

    @Override
    public void update(UUID id, User user) {
        UserJpaEntity entity =
                userPersistenceMapper.toJpaEntity(user);

        userJpaRepository.save(entity);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userJpaRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByEmailAndIdNot(String email, UUID id) {
        return userJpaRepository.existsByEmailAndIdNot(email, id);
    }

    @Override
    public boolean existsByUsernameAndIdNot(String username, UUID id) {
        return userJpaRepository.existsByUsernameAndIdNot(username, id);
    }
    
}
