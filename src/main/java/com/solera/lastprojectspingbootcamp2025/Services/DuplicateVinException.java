package com.solera.lastprojectspingbootcamp2025.Services;

public class DuplicateVinException extends RuntimeException {
    public DuplicateVinException(String vin) {
        super("El VIN '" + vin + "' ya está registrado en la base de datos.");
    }
}
