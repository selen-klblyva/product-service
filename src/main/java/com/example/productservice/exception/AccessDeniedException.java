package com.example.productservice.exception;

import lombok.Getter;

@Getter
public class AccessDeniedException extends RuntimeException {
    private final String errorCode;
    public AccessDeniedException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
}