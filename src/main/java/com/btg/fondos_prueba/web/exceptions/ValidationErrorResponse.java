package com.btg.fondos_prueba.web.exceptions;


import java.util.List;


public class ValidationErrorResponse {

    private List<ValidationError> errors;

    public static class ValidationError {
        private String field;
        private String message;

        public ValidationError() {
        }
        public ValidationError(String field, String message) {
            this.field = field;
            this.message = message;
        }

        public String getField() {
            return field;
        }

        public void setField(String field) {
            this.field = field;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }

    public ValidationErrorResponse() {
    }

    public ValidationErrorResponse(List<ValidationError> errors) {
        this.errors = errors;
    }

    public List<ValidationError> getErrors() {
        return errors;
    }

    public void setErrors(List<ValidationError> errors) {
        this.errors = errors;
    }
}