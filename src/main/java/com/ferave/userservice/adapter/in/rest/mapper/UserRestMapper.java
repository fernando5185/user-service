package com.ferave.userservice.adapter.in.rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ferave.userservice.adapter.in.rest.dto.user.UserRequestDto;
import com.ferave.userservice.adapter.in.rest.dto.user.UserResponseDto;
import com.ferave.userservice.application.user.command.RegisterUserCommand;
import com.ferave.userservice.application.user.result.RegisterUserResult;

@Mapper (
    componentModel = "spring"
)
public interface UserRestMapper {

    RegisterUserCommand toCommand(UserRequestDto userRequestDto);

    @Mapping(target = "keycloakId", ignore = true)
    UserResponseDto toResponse(RegisterUserResult registerUserResult);
}
