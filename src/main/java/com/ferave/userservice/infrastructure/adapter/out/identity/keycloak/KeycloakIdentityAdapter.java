package com.ferave.userservice.infrastructure.adapter.out.identity.keycloak;

import java.util.Optional;

import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;
import com.ferave.userservice.domain.identity.Identity;
import com.ferave.userservice.infrastructure.adapter.out.identity.keycloak.exceptions.IdentityNotFoundException;
import com.ferave.userservice.infrastructure.adapter.out.identity.keycloak.exceptions.KeycloakIntegrationException;
import com.ferave.userservice.infrastructure.adapter.out.identity.keycloak.mapper.KeycloakUserRepresentationMapper;

import jakarta.ws.rs.core.Response;

@Service 
public class KeycloakIdentityAdapter implements IdentityProviderPort {

    private final Keycloak keycloak;
    private final KeycloakUserRepresentationMapper mapper;

    public KeycloakIdentityAdapter(Keycloak keycloak, KeycloakUserRepresentationMapper mapper) {
        this.keycloak = keycloak;
        this.mapper = mapper;
    }

    private UsersResource userResource() {
        return keycloak.realm(realm).users();
    }

    @Value ("${keycloak.realm}")
    private String realm;

    @Override
    public Identity saveUserIdentity(Identity identity) {
        UserRepresentation userRepresentation = mapper.toIdentityEntity(identity);

        try (Response response = keycloak.realm(realm)
            .users()
            .create(userRepresentation)) {

            int status = response.getStatus();

            if (status != Response.Status.CREATED.getStatusCode()) {

                String responseBody = response.hasEntity()
                    ? response.readEntity(String.class)
                    : "No response body";

                throw new KeycloakIntegrationException(
                    "Keycloak returned status: " + status
                    + " - " + responseBody
                );
            }

            String keycloakId = CreatedResponseUtil.getCreatedId(response);
            userRepresentation.setId(keycloakId);
            return mapper.toIdentityDomain(userRepresentation);
        }
    }

    @Override
    public void deleteUserIdentityById(String keycloakId) {
        userResource().get(keycloakId).remove();
    }

    @Override
    public Optional<Identity> findUserIdentityById(String keycloakId) {
        try {
            UserRepresentation userRepresentation = 
                userResource()
                    .get(keycloakId)
                    
                    .toRepresentation();
            return Optional.of(
                mapper.toIdentityDomain(userRepresentation)
            );
        } catch (IdentityNotFoundException e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean isUserIdentityDeleted(String keycloakId) {
        if (keycloakId == null || keycloakId.isEmpty()) {
            throw new KeycloakIntegrationException("Keycloak ID cannot be null or empty");
        }
        try {
            userResource().get(keycloakId).toRepresentation();
            return false; // User exists, not deleted
        } catch (IdentityNotFoundException e) {
            return true; // User not found, considered deleted
        }
    }
}
