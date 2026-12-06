package com.pragma.users.api.dto.response.common;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // ROLES
    ROLE_NOT_FOUND("RO01", "El rol no se encontró", HttpStatus.NOT_FOUND),

    // USERS
    MINOR_USER("US03", "El usuario debe ser mayor de edad", HttpStatus.BAD_REQUEST),

    //GENERIC
    INVALID_FIELDS("GE01", "Campos inválidos", HttpStatus.BAD_REQUEST),
    ;

    private final String code;
    private final String description;
    private final HttpStatus httpStatus;
}
