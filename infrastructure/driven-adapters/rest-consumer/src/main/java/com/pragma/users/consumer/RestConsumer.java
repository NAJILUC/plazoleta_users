package com.pragma.users.consumer;

import com.pragma.users.model.exceptions.EmployeeAssociationException;
import com.pragma.users.model.exceptions.InvalidCredentialsException;
import com.pragma.users.model.exceptions.PlazoletaServiceUnavailableException;
import com.pragma.users.model.exceptions.RestaurantNotFoundException;
import com.pragma.users.model.plazoleta.EmployeeRestaurantAssociation;
import com.pragma.users.model.plazoleta.getaways.PlazoletaGetaway;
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
                throw new EmployeeAssociationException("Invalid employee association request");
            }
            if (status == 404) {
                throw new RestaurantNotFoundException("Restaurant not found for owner");
            }
            if (status == 401 || status == 403) {
                throw new InvalidCredentialsException("Authentication or authorization failed in Plazoleta");
            }
            if (exception.getStatusCode().is5xxServerError()) {
                throw new PlazoletaServiceUnavailableException("Plazoleta service is unavailable");
            }

            throw exception;

        } catch (ResourceAccessException exception) {
            throw new PlazoletaServiceUnavailableException("Plazoleta service is unavailable");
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
