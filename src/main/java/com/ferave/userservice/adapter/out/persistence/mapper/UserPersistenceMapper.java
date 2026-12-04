package com.ferave.userservice.adapter.out.persistence.mapper;

import org.mapstruct.Mapper;

import com.ferave.userservice.adapter.out.persistence.entity.UserJpaEntity;
import com.ferave.userservice.domain.model.User;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    UserJpaEntity toJpaEntity(User user);

    User toDomain(UserJpaEntity entity);
}
