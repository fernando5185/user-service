package com.ferave.userservice.adapter.out.identity.keycloak.mapper;

import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.ferave.userservice.domain.identity.Identity;

@Mapper (
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface KeycloakUserRepresentationMapper {
    
    UserRepresentation toIdentityEntity(Identity identity);

    Identity toIdentityDomain(UserRepresentation userRepresentation);
}
