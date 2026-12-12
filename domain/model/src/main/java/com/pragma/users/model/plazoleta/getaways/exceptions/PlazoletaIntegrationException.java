package com.pragma.users.model.plazoleta.getaways.exceptions;

public class PlazoletaIntegrationException extends RuntimeException {

    private final PlazoletaIntegrationError error;

    public PlazoletaIntegrationException(PlazoletaIntegrationError error) {
        this.error = error;
    }

    public PlazoletaIntegrationError getError() {
        return error;
    }
}
