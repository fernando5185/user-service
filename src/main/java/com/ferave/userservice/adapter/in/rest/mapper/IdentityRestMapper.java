package com.ferave.userservice.adapter.in.rest.mapper;

import org.mapstruct.Mapper;

import com.ferave.userservice.adapter.in.rest.dto.identity.IdentityRequestDto;
import com.ferave.userservice.adapter.in.rest.dto.identity.IdentityResponseDto;
import com.ferave.userservice.application.identity.command.RegisterIdentityCommand;
import com.ferave.userservice.application.identity.result.RegisterIdentityResult;

@Mapper (
    componentModel = "spring"
)
public interface IdentityRestMapper {

    RegisterIdentityCommand toCommand(IdentityRequestDto identityRequestDto);

    IdentityResponseDto toResponse(RegisterIdentityResult registerIdentityResult);

}
