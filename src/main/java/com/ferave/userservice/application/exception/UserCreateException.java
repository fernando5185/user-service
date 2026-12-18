package com.ferave.userservice.application.exception;

public class UserCreateException extends RuntimeException {
    
    public UserCreateException(String message) {
        super(message);
    }

    public UserCreateException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
