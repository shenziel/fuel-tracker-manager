package com.manager.fuelmanagement.exception;

public class VehicleNotFoundException extends ApiException {
    public VehicleNotFoundException(String licensePlate) {
        super("Vehicle with license plate '" + licensePlate + "' not found.", "VEHICLE_NOT_FOUND");
    }
}
