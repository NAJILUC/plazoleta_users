package com.pragma.users.model.exceptions;

public class DocumentNumberAlreadyExistException extends RuntimeException {
    public DocumentNumberAlreadyExistException(String message) {
        super(message);
    }
}
