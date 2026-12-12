package com.pragma.users.consumer;

import com.pragma.users.model.exceptions.*;
import com.pragma.users.model.plazoleta.EmployeeRestaurantAssociation;
import com.pragma.users.model.plazoleta.getaways.PlazoletaGetaway;
import com.pragma.users.model.plazoleta.getaways.exceptions.PlazoletaIntegrationError;
import com.pragma.users.model.plazoleta.getaways.exceptions.PlazoletaIntegrationException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Service
public class RestConsumer implements PlazoletaGetaway {
    private final RestClient restClient;

    public RestConsumer(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    @CircuitBreaker(name = "plazoletaService")
    public void createEmployee(EmployeeRestaurantAssociation employeeRestaurantAssociation) {
        try {
            String token = getCurrentToken();
            restClient
                    .post()
                    .uri("employees-restaurants")
                    .body(employeeRestaurantAssociation)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                    .retrieve()
                    .toBodilessEntity();

        } catch (RestClientResponseException exception) {

            int status = exception.getStatusCode().value();

            if (status == 400) {
                throw new PlazoletaIntegrationException(PlazoletaIntegrationError.EMPLOYEE_ASSOCIATION);
            }
            if (status == 404) {
                throw new PlazoletaIntegrationException(PlazoletaIntegrationError.RESTAURANT_NOT_FOUND);
            }
            if (status == 401 || status == 403) {
                throw new DomainException(DomainError.INVALID_CREDENTIALS);
            }
            if (exception.getStatusCode().is5xxServerError()) {
                throw new PlazoletaIntegrationException(PlazoletaIntegrationError.PLAZOLETA_SERVICE_UNAVAILABLE);
            }

            throw exception;

        } catch (ResourceAccessException exception) {
            throw new PlazoletaIntegrationException(PlazoletaIntegrationError.PLAZOLETA_SERVICE_UNAVAILABLE);
        }
    }

    private String getCurrentToken() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (!(authentication instanceof JwtAuthenticationToken jwtAuthentication)) {
            throw new IllegalStateException("No valid JWT found in security context");
        }

        return jwtAuthentication.getToken().getTokenValue();
    }
}
