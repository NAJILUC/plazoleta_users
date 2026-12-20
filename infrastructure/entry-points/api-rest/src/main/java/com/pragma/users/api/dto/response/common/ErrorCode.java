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
    USER_IS_NOT_CLIENT("US07", "El usuario no es cliente", HttpStatus.BAD_REQUEST),
    INVALID_USER_BY_ID_AND_EMAIL("US08", "El ID y correo del usuario no coinciden", HttpStatus.BAD_REQUEST),

    //GENERIC
    INVALID_FIELDS("GE01", "Campos inválidos", HttpStatus.BAD_REQUEST),
    ADMIN_USER_INITIALIZATION("GE02", "Error en la validacion edl usuario admin", HttpStatus.INTERNAL_SERVER_ERROR),

    // SECURITY
    INVALID_CREDENTIALS("SE01", "Credenciales inválidas", HttpStatus.UNAUTHORIZED),
    ACCESS_DENIED("SE02", "No tienes permisos para realizar esta operación", HttpStatus.FORBIDDEN),
    AUTHENTICATION_REQUIRED("SE03", "Se requiere una autenticación válida", HttpStatus.UNAUTHORIZED),

    //RESTAURANTS
    RESTAURANT_NOT_FOUND("RE01", "Restaurante no encontrado por su dueno", HttpStatus.NOT_FOUND),

    // EXTERNAL
    USER_SERVICE_UNAVAILABLE("EX01", "Servicio de usuarios no disponible", HttpStatus.SERVICE_UNAVAILABLE),
    PLAZOLETA_SERVICE_UNAVAILABLE("EX02", "Servicio de usuarios no disponible", HttpStatus.SERVICE_UNAVAILABLE),
    INVALID_EMPLOYEE_ASSOCIATION("EX03", "Error en la asociacion de empleado y restaurante", HttpStatus.BAD_REQUEST),
    ;

    private final String code;
    private final String description;
    private final HttpStatus httpStatus;
}
