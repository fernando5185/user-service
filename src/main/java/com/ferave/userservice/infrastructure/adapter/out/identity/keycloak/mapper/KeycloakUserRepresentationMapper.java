package com.ferave.userservice.infrastructure.adapter.out.identity.keycloak.mapper;

import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.Mapper;

import com.ferave.userservice.domain.identity.Identity;

@Mapper (componentModel = "spring")
public interface KeycloakUserRepresentationMapper {
    
    UserRepresentation toIdentityEntity(Identity identity);

    Identity toIdentityDomain(UserRepresentation userRepresentation);
}
