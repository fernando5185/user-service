package com.ferave.userservice.application.identity.port.out;

import java.util.Optional;

import com.ferave.userservice.domain.identity.Identity;

public interface IdentityProviderPort  {

    Identity saveUserIdentity(Identity userIdentityRequest);

    Optional<Identity> findUserIdentityById(String keycloakId);

    void deleteUserIdentityById(String keycloakId);

    boolean isUserIdentityDeleted(String keycloakId);
}
