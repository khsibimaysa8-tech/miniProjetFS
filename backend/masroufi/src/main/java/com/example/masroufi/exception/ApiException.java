package com.example.masroufi.exception;

import org.springframework.http.HttpStatus;

// Une exception métier avec son code HTTP (404, 409, 401, 403...)
public class ApiException extends RuntimeException {
    private final HttpStatus status;

    public ApiException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}