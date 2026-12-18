package com.ferave.userservice.adapter.in.rest.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

    VALIDATION_FAILED(
        HttpStatus.BAD_REQUEST,
        "Validation Failed",
        "One or more fields contain invalid values."
    ),

    INVALID_REQUEST_BODY(
        HttpStatus.BAD_REQUEST,
        "Invalid Request Body",
        "The request body is invalid or unreadable."
    ),

    RESOURCE_NOT_FOUND(
        HttpStatus.NOT_FOUND,
        "Resource Not Found",
        "The requested resource was not found."
    ),

    IDENTITY_NOT_FOUND(
        HttpStatus.NOT_FOUND,
        "Identity Not Found",
        "The requested identity was not found."
    ),

    EMAIL_ALREADY_EXISTS(
        HttpStatus.CONFLICT,
        "Email Already Exists",
        "The email address is already registered."
    ),

    USERNAME_ALREADY_EXISTS(
        HttpStatus.CONFLICT,
        "Username Already Exists",
        "The username is already registered."
    ),

    KEYCLOAK_USER_ALREADY_EXISTS(
        HttpStatus.CONFLICT,
        "Identity Already Exists",
        "The identity is already registered."
    ),

    KEYCLOAK_ERROR(
        HttpStatus.BAD_GATEWAY,
        "Identity Provider Error",
        "An error occurred while communicating with the identity provider."
    ),

    INTERNAL_SERVER_ERROR(
        HttpStatus.INTERNAL_SERVER_ERROR,
        "Internal Server Error",
        "An unexpected internal error occurred."
    ),

    METHOD_NOT_ALLOWED(
        HttpStatus.METHOD_NOT_ALLOWED,
        "Method Not Allowed",
        "The HTTP method is not supported for this resource."
    ),

    MISSING_PARAMETER(
        HttpStatus.BAD_REQUEST,
        "Missing Parameter",
        "A required request parameter is missing."
    ),

    INVALID_PARAMETER_TYPE(
        HttpStatus.BAD_REQUEST,
        "Invalid Parameter Type",
        "A request parameter has an invalid type."
    ),

    UNSUPPORTED_CONTENT_TYPE(
        HttpStatus.UNSUPPORTED_MEDIA_TYPE,
        "Unsupported Media Type",
        "The request content type is not supported."
    ),

    NOT_ACCEPTABLE(
        HttpStatus.NOT_ACCEPTABLE,
        "Not Acceptable",
        "The requested response format is not supported."
    ),

    MISSING_PATH_VARIABLE(
        HttpStatus.INTERNAL_SERVER_ERROR,
        "Missing Path Variable",
        "An internal request mapping configuration error occurred."
    ),

    AUTHENTICATION_FAILED(
        HttpStatus.UNAUTHORIZED,
        "Authentication Failed",
        "Authentication is required or invalid."
    ),

    ACCESS_DENIED(
        HttpStatus.FORBIDDEN,
        "Access Denied",
        "You do not have permission to access this resource."
    );

    private final HttpStatus status;
    private final String title;
    private final String detail;

    ErrorCode(
        HttpStatus status,
        String title,
        String detail
    ) {
        this.status = status;
        this.title = title;
        this.detail = detail;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getTitle() {
        return title;
    }

    public String getDetail() {
        return detail;
    }

    public String getValue() {
        return name();
    }
}

