package com.ferave.userservice.adapter.out.identity.keycloak.exceptions;

public class IdentityNotFoundException extends RuntimeException {

    public IdentityNotFoundException(String message) {
        super(message);
    }

}
