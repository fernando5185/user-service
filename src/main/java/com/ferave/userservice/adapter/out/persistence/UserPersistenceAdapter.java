package com.ferave.userservice.adapter.out.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.ferave.userservice.adapter.out.persistence.entity.UserJpaEntity;
import com.ferave.userservice.adapter.out.persistence.mapper.UserPersistenceMapper;
import com.ferave.userservice.application.user.common.PageQuery;
import com.ferave.userservice.application.user.common.PageResult;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.domain.user.User;

import lombok.RequiredArgsConstructor;

@Repository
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
    public PageResult<User> findAll(PageQuery pageQuery) {

        Pageable pegeable = PageRequest.of(
            pageQuery.page(),
            pageQuery.size()
        );

        Page<UserJpaEntity> pageResult = 
            userJpaRepository.findAll(pegeable);

        List<User> users = pageResult.getContent().stream()
            .map(userPersistenceMapper::toDomain)
            .toList();

        return new PageResult<>(
            users,
            pageResult.getNumber(),
            pageResult.getSize(),
            pageResult.getTotalElements(),
            pageResult.getTotalPages()
        );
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
