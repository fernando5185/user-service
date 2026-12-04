package com.ferave.userservice.domain.exception;

public class UserCreateException extends RuntimeException {
    
    public UserCreateException(String message) {
        super(message);
    }

    public UserCreateException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
