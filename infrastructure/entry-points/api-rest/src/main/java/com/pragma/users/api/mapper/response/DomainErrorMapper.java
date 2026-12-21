package com.pragma.users.api.mapper.response;

import com.pragma.users.api.dto.response.common.ErrorCode;
import com.pragma.users.model.exceptions.DomainError;
import org.springframework.stereotype.Component;

@Component
public class DomainErrorMapper {

    public ErrorCode toErrorCode(DomainError error) {
        return switch (error) {
            case USER_NOT_FOUND -> ErrorCode.USER_NOT_FOUND;
            case USER_IS_NOT_OWNER -> ErrorCode.USER_IS_NOT_OWNER;
            case ROLE_NOT_FOUND -> ErrorCode.ROLE_NOT_FOUND;
            case MINOR_USER -> ErrorCode.MINOR_USER;
            case INVALID_CREDENTIALS -> ErrorCode.INVALID_CREDENTIALS;
            case EMAIL_ALREADY_EXIST -> ErrorCode.USER_EMAIL_ALREADY_EXISTS;
            case DOCUMENT_NUMBER_ALREADY_EXIST -> ErrorCode.USER_DOCUMENT_NUMBER_ALREADY_EXISTS;
            case BAD_ADMIN_USER_INITIALIZER -> ErrorCode.ADMIN_USER_INITIALIZATION;
            case USER_IS_NOT_CLIENT -> ErrorCode.USER_IS_NOT_CLIENT;
            case INVALID_USER_ID_AND_EMAIL -> ErrorCode.INVALID_USER_BY_ID_AND_EMAIL;
        };
    }
}
