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
    MINOR_USER("US01", "El usuario debe ser mayor de edad", HttpStatus.BAD_REQUEST),
    USER_EMAIL_ALREADY_EXISTS("US02", "El correo electrónico del usuario ya existe", HttpStatus.BAD_REQUEST),
    USER_DOCUMENT_NUMBER_ALREADY_EXISTS("US03", "El número de documento del usuario ya existe", HttpStatus.BAD_REQUEST),
    USER_NOT_FOUND("US04", "El usuario no se encontró", HttpStatus.NOT_FOUND),
    USER_IS_NOT_OWNER("US05", "El usuario no es propietario", HttpStatus.BAD_REQUEST),

    //GENERIC
    INVALID_FIELDS("GE01", "Campos inválidos", HttpStatus.BAD_REQUEST),

    // SECURITY
    INVALID_CREDENTIALS("SE01", "Credenciales inválidas", HttpStatus.UNAUTHORIZED),
    ACCESS_DENIED("SE02", "No tienes permisos para realizar esta operación", HttpStatus.FORBIDDEN),
    AUTHENTICATION_REQUIRED("SE03", "Se requiere una autenticación válida", HttpStatus.UNAUTHORIZED),
    ;

    private final String code;
    private final String description;
    private final HttpStatus httpStatus;
}
