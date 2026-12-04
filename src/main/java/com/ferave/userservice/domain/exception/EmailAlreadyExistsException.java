package com.ferave.userservice.domain.exception;

public class EmailAlreadyExistsException  extends RuntimeException {
    
    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
