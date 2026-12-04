package com.ferave.userservice.adapter.out.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.springframework.data.domain.Page;

import com.ferave.userservice.adapter.in.rest.dto.UserRequestDto;
import com.ferave.userservice.adapter.in.rest.dto.UserResponseDto;
import com.ferave.userservice.adapter.in.rest.dto.UserUpdateDto;
import com.ferave.userservice.adapter.out.persistence.entity.UserJpaEntity;

@Mapper(componentModel = "spring", 
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
    unmappedTargetPolicy = ReportingPolicy.WARN
) 
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "enabled", constant = "true")
    @Mapping(target = "keycloakId", ignore = true)
    UserJpaEntity toEntity(UserRequestDto userRequestDto);

    UserResponseDto toDto(UserJpaEntity user);

    default Page<UserResponseDto> toDtoList(Page<UserJpaEntity> users) {
        return users.map(this::toDto);
    };

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "keycloakId", ignore = true)
    void updateUser(UserUpdateDto updateDto, @MappingTarget UserJpaEntity entity);

}
 