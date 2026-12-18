package com.ferave.userservice.application.user.port.out;

import java.util.Optional;
import java.util.UUID;

import com.ferave.userservice.application.user.common.PageQuery;
import com.ferave.userservice.application.user.common.PageResult;
import com.ferave.userservice.domain.user.User;

public interface UserRepositoryPort {

    User save(User user);

    Optional<User> findById(UUID id);

    PageResult<User> findAll(PageQuery pageQuery);

    void deleteById(UUID id);

    void update(UUID id, User user);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByEmailAndIdNot(
            String email,
            UUID id);

    boolean existsByUsernameAndIdNot(
            String username,
            UUID id
        );

}
