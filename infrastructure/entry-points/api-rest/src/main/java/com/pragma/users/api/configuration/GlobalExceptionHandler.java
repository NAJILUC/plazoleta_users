package com.pragma.users.api.configuration;

import com.pragma.users.api.dto.response.common.ErrorCode;
import com.pragma.users.api.dto.response.common.ErrorResponse;
import com.pragma.users.model.exceptions.DocumentNumberAlreadyExistException;
import com.pragma.users.model.exceptions.EmailAlreadyExistException;
import com.pragma.users.model.exceptions.MinorUserException;
import com.pragma.users.model.exceptions.RoleNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
@RequiredArgsConstructor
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

        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(response);
    }

}
