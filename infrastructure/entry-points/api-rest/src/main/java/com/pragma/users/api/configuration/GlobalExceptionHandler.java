package com.pragma.users.api.configuration;

import com.pragma.users.api.dto.response.common.ErrorCode;
import com.pragma.users.api.dto.response.common.ErrorResponse;
import com.pragma.users.model.exceptions.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
@RequiredArgsConstructor
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        Map<String, String> fields = new LinkedHashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        fields.putIfAbsent(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        ErrorCode errorCode = ErrorCode.INVALID_FIELDS;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription(),
                fields
        );

        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(RoleNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRoleNotFound() {
        ErrorCode errorCode = ErrorCode.ROLE_NOT_FOUND;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Rol no encontrado");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(MinorUserException.class)
    public ResponseEntity<ErrorResponse> handleMinorUser() {
        ErrorCode errorCode = ErrorCode.MINOR_USER;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Usuario menor de edad");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(EmailAlreadyExistException.class)
    public ResponseEntity<ErrorResponse> handleEmailAlreadyExist() {
        ErrorCode errorCode = ErrorCode.USER_EMAIL_ALREADY_EXISTS;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Email ya existe");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(DocumentNumberAlreadyExistException.class)
    public ResponseEntity<ErrorResponse> handleDocumentNumberAlreadyExist() {
        ErrorCode errorCode = ErrorCode.USER_DOCUMENT_NUMBER_ALREADY_EXISTS;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Número de documento ya existe");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound() {
        ErrorCode errorCode = ErrorCode.USER_NOT_FOUND;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Usuario no encontrado");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(UserIsNotOwnerException.class)
    public ResponseEntity<ErrorResponse> handleUserIsNotOwner() {
        ErrorCode errorCode = ErrorCode.USER_IS_NOT_OWNER;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Usuario no tiene rol propietario");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCredentials(){
        ErrorCode errorCode = ErrorCode.INVALID_CREDENTIALS;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Credenciales invalidas");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(PlazoletaServiceUnavailableException.class)
    public ResponseEntity<ErrorResponse> handlePlazoletaServiceUnavailable() {
        ErrorCode errorCode = ErrorCode.PLAZOLETA_SERVICE_UNAVAILABLE;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Servicio de plazoleta no disponible");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(EmployeeAssociationException.class)
    public ResponseEntity<ErrorResponse> handleEmployeeAssociation(){
        ErrorCode errorCode = ErrorCode.INVALID_EMPLOYEE_ASSOCIATION;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Error validando la relacion de empleado con restaurante");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

    @ExceptionHandler(RestaurantNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRestaurantNotFound() {
        ErrorCode errorCode = ErrorCode.RESTAURANT_NOT_FOUND;

        ErrorResponse response = new ErrorResponse(
                errorCode.getCode(),
                errorCode.getDescription()
        );

        log.error("Restaurante no encontrado por su dueno");
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }
}
