package com.ferave.userservice.application.identity.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.ferave.userservice.domain.identity.Identity;
import com.ferave.userservice.infrastructure.adapter.out.identity.dto.request.IdentityRequestDto;
import com.ferave.userservice.infrastructure.adapter.out.identity.dto.response.IdentityResponseDto;

@Mapper (componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.WARN
) 
public interface KeycloakIdentityMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "enabled", constant = "true")
    Identity toEntity(IdentityRequestDto userIdentityRequestDto);
    
    IdentityResponseDto toDto(Identity identity);

    List<IdentityResponseDto> toDtoList(
        List<Identity> identities
    );
}
