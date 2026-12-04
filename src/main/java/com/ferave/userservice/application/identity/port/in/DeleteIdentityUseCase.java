package com.ferave.userservice.application.identity.port.in;

public interface DeleteIdentityUseCase {

    void deleteIdentityById(String keycloakId);

}
