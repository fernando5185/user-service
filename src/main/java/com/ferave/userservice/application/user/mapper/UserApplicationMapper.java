package com.ferave.userservice.application.user.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.ferave.userservice.application.user.command.UpdateUserCommand;
import com.ferave.userservice.application.user.result.UserResult;
import com.ferave.userservice.domain.user.User;

@Mapper(
    componentModel = "spring"
)
public interface UserApplicationMapper {

    UserResult toUserResult(User user);

    User toUser(UserResult userResult);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "keycloakId", ignore = true)
    void updateUser(UpdateUserCommand updateCommand, @MappingTarget User entity);

}
