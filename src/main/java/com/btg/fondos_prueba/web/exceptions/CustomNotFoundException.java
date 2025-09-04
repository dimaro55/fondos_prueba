package com.btg.fondos_prueba.web.exceptions;

import lombok.Getter;

import java.util.Collections;


public class CustomNotFoundException extends RuntimeException{

    private final ValidationErrorResponse errorResponse;

    public CustomNotFoundException(String field, String message) {
        super(message);
        this.errorResponse = new ValidationErrorResponse(
                Collections.singletonList(new ValidationErrorResponse.ValidationError(field, message))
        );
    }

    public ValidationErrorResponse getErrorResponse() {
        return errorResponse;
    }
}