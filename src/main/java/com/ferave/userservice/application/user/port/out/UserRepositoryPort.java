package com.ferave.userservice.application.user.port.out;

import java.util.Optional;
import java.util.UUID;

import com.ferave.userservice.application.user.common.PageQuery;
import com.ferave.userservice.application.user.common.PageResult;
import com.ferave.userservice.domain.model.User;

public interface UserRepositoryPort {

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    User save(User user);

    Optional<User> findById(UUID id);

    PageResult<User> findAll(PageQuery query);

    void deleteById(UUID id);

}
