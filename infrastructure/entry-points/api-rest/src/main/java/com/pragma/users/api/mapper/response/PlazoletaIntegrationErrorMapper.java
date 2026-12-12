package com.pragma.users.api.mapper.response;

import com.pragma.users.api.dto.response.common.ErrorCode;
import com.pragma.users.model.plazoleta.getaways.exceptions.PlazoletaIntegrationError;
import org.springframework.stereotype.Component;

@Component
public class PlazoletaIntegrationErrorMapper {

    public ErrorCode toErrorCode(PlazoletaIntegrationError error) {
        return switch (error) {
            case EMPLOYEE_ASSOCIATION -> ErrorCode.INVALID_EMPLOYEE_ASSOCIATION;
            case RESTAURANT_NOT_FOUND -> ErrorCode.RESTAURANT_NOT_FOUND;
            case PLAZOLETA_SERVICE_UNAVAILABLE -> ErrorCode.PLAZOLETA_SERVICE_UNAVAILABLE;
        };
    }
}
