package com.ferave.userservice.infrastructure.adapter.out.persistence.mapper;

import org.mapstruct.Mapper;

import com.ferave.userservice.domain.user.User;
import com.ferave.userservice.infrastructure.adapter.out.persistence.entity.UserJpaEntity;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    UserJpaEntity toJpaEntity(User user);

    User toDomain(UserJpaEntity entity);
}
