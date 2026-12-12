package com.pragma.users.model.exceptions;

public enum DomainError {
    USER_NOT_FOUND,
    USER_IS_NOT_OWNER,
    ROLE_NOT_FOUND,
    MINOR_USER,
    INVALID_CREDENTIALS,
    EMAIL_ALREADY_EXIST,
    DOCUMENT_NUMBER_ALREADY_EXIST,
    BAD_ADMIN_USER_INITIALIZER
}
