package com.ferave.userservice.adapter.out.persistence;

import com.ferave.userservice.application.user.common.PageQuery;
import com.ferave.userservice.application.user.common.PageResult;
import com.ferave.userservice.application.user.port.out.UserRepositoryPort;
import com.ferave.userservice.domain.model.User;
import com.ferave.userservice.adapter.out.persistence.entity.UserJpaEntity;
import com.ferave.userservice.adapter.out.persistence.mapper.UserPersistenceMapper;
import com.ferave.userservice.adapter.out.persistence.repository.UserJpaRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;
    private final UserPersistenceMapper userPersistenceMapper;

    @Override
    public boolean existsByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userJpaRepository.existsByUsername(username);
    }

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
    public PageResult<User> findAll(PageQuery query) {

        Sort.Direction direction =
                Sort.Direction.fromString(query.direction());

        PageRequest pageable = PageRequest.of(
                query.page(),
                query.size(),
                Sort.by(direction, query.sortBy())
        );

        Page<UserJpaEntity> page =
                userJpaRepository.findAll(pageable);

        return new PageResult<>(
                page.getContent()
                        .stream()
                        .map(userPersistenceMapper::toDomain)
                        .toList(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    @Override
    public void deleteById(UUID id) {
        userJpaRepository.deleteById(id);
    }
}
