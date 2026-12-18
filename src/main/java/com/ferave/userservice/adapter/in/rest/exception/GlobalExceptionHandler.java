package com.ferave.userservice.adapter.in.rest.exception;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.ferave.userservice.adapter.out.identity.keycloak.exceptions.IdentityNotFoundException;
import com.ferave.userservice.adapter.out.identity.keycloak.exceptions.KeycloakIntegrationException;
import com.ferave.userservice.adapter.out.identity.keycloak.exceptions.KeycloakUserAlreadyExistsException;
import com.ferave.userservice.domain.exception.EmailAlreadyExistsException;
import com.ferave.userservice.domain.exception.ResourceNotFoundException;
import com.ferave.userservice.domain.exception.UserNameAlreadyExistsException;

import jakarta.servlet.http.HttpServletRequest;



@RestControllerAdvice
public class GlobalExceptionHandler
        extends ResponseEntityExceptionHandler {

    private static final Logger log =
        LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private final ProblemDetailFactory problemDetailFactory;

    public GlobalExceptionHandler(
        ProblemDetailFactory problemDetailFactory
    ) {
        this.problemDetailFactory = problemDetailFactory;
    }

    private ProblemDetail createProblem(
        ErrorCode errorCode,
        WebRequest request
    ) {
        return problemDetailFactory.create(
            errorCode,
            extractRequestUri(request)
        );
    }

    private String extractRequestUri(WebRequest request) {
    if (request instanceof ServletWebRequest servletWebRequest) {
        HttpServletRequest servletRequest =
            servletWebRequest.getRequest();

        return servletRequest.getRequestURI();
    }

    return null;
}

    private ResponseEntity<Object> buildResponse(
        ErrorCode errorCode,
        WebRequest request
    ) {
        ProblemDetail problem = createProblem(errorCode, request);

        return handleExceptionInternal(
            null,
            problem,
            new HttpHeaders(),
            errorCode.getStatus(),
            request
        );
    }

    // Business exceptions

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> handleResourceNotFound(
        ResourceNotFoundException exception,
        WebRequest request
    ) {
        return buildResponse(
            ErrorCode.RESOURCE_NOT_FOUND,
            request
        );
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Object> handleEmailAlreadyExists(
        EmailAlreadyExistsException exception,
        WebRequest request
    ) {
        return buildResponse(
            ErrorCode.EMAIL_ALREADY_EXISTS,
            request
        );
    }

    @ExceptionHandler(UserNameAlreadyExistsException.class)
    public ResponseEntity<Object> handleUsernameAlreadyExists(
        UserNameAlreadyExistsException exception,
        WebRequest request
    ) {
        return buildResponse(
            ErrorCode.USERNAME_ALREADY_EXISTS,
            request
        );
    }

    @ExceptionHandler(KeycloakUserAlreadyExistsException.class)
    public ResponseEntity<Object> handleKeycloakUserAlreadyExists(
        KeycloakUserAlreadyExistsException exception,
        WebRequest request
    ) {
        return buildResponse(
            ErrorCode.KEYCLOAK_USER_ALREADY_EXISTS,
            request
        );
    }

    @ExceptionHandler(IdentityNotFoundException.class)
    public ResponseEntity<Object> handleIdentityNotFound(
        IdentityNotFoundException exception,
        WebRequest request
    ) {
        return buildResponse(
            ErrorCode.IDENTITY_NOT_FOUND,
            request
        );
    }

    @ExceptionHandler(KeycloakIntegrationException.class)
    public ResponseEntity<Object> handleKeycloakIntegration(
        KeycloakIntegrationException exception,
        WebRequest request
    ) {
        log.error("Identity provider integration failed", exception);

        return buildResponse(
            ErrorCode.KEYCLOAK_ERROR,
            request
        );
    }

    // Validation exceptions

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
        MethodArgumentNotValidException exception,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request
    ) {

        ProblemDetail problem = createProblem(
            ErrorCode.VALIDATION_FAILED,
            request
        );

        Map<String, List<String>> errors = new LinkedHashMap<>();

        exception.getBindingResult()
            .getFieldErrors()
            .forEach(error ->
                errors.computeIfAbsent(
                    error.getField(),
                    key -> new ArrayList<>()
                ).add(error.getDefaultMessage() != null
                    ? error.getDefaultMessage()
                    : "Invalid value.")
            );

        problem.setProperty("errors", errors);

        return handleExceptionInternal(
            exception,
            problem,
            headers,
            status,
            request
        );
    }

    // HTTP exceptions

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
        HttpMessageNotReadableException exception,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request
    ) {
        return handleExceptionInternal(
            exception,
            createProblem(ErrorCode.INVALID_REQUEST_BODY, request),
            headers,
            status,
            request
        );
    }

    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(
        HttpRequestMethodNotSupportedException exception,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request
    ) {
        return handleExceptionInternal(
            exception,
            createProblem(ErrorCode.METHOD_NOT_ALLOWED, request),
            headers,
            status,
            request
        );
    }

    @Override
    protected ResponseEntity<Object> handleMissingServletRequestParameter(
        MissingServletRequestParameterException exception,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request
    ) {
        return handleExceptionInternal(
            exception,
            createProblem(ErrorCode.MISSING_PARAMETER, request),
            headers,
            status,
            request
        );
    }

    @Override
    protected ResponseEntity<Object> handleTypeMismatch(
        TypeMismatchException exception,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request
    ) {
        return handleExceptionInternal(
            exception,
            createProblem(ErrorCode.INVALID_PARAMETER_TYPE, request),
            headers,
            status,
            request
        );
    }

    @Override
    protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(
        HttpMediaTypeNotSupportedException exception,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request
    ) {
        return handleExceptionInternal(
            exception,
            createProblem(ErrorCode.UNSUPPORTED_CONTENT_TYPE, request),
            headers,
            status,
            request
        );
    }

    @Override
    protected ResponseEntity<Object> handleHttpMediaTypeNotAcceptable(
        HttpMediaTypeNotAcceptableException exception,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request
    ) {
        return handleExceptionInternal(
            exception,
            createProblem(ErrorCode.NOT_ACCEPTABLE, request),
            headers,
            status,
            request
        );
    }

    @Override
    protected ResponseEntity<Object> handleMissingPathVariable(
        MissingPathVariableException exception,
        HttpHeaders headers,
        HttpStatusCode status,
        WebRequest request
    ) {
        return handleExceptionInternal(
            exception,
            createProblem(ErrorCode.MISSING_PATH_VARIABLE, request),
            headers,
            status,
            request
        );
    }

    // Unexpected exceptions

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleUnexpectedException(
        Exception exception,
        WebRequest request
    ) {

        log.error("Unexpected application error", exception);

        return buildResponse(
            ErrorCode.INTERNAL_SERVER_ERROR,
            request
        );
    }
}


