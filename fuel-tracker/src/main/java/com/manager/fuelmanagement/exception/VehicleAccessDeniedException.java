package com.manager.fuelmanagement.exception;

public class VehicleAccessDeniedException extends ApiException {
    public VehicleAccessDeniedException(String licensePlate) {
        super("Access denied for vehicle with license plate '" + licensePlate + "'.", "ACCESS_DENIED");
    }
}
