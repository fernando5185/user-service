package com.ferave.userservice.adapter.out.identity.keycloak.exceptions;

public class KeycloakUserAlreadyExistsException extends RuntimeException {

    public KeycloakUserAlreadyExistsException(String message) {
        super(message);
    }

    public KeycloakUserAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }

}
