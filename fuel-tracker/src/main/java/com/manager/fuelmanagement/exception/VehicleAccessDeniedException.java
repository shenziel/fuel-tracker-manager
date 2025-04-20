package com.manager.fuelmanagement.exception;

public class VehicleAccessDeniedException extends RuntimeException {
    public VehicleAccessDeniedException(String licensePlate) {
        super("Access denied for vehicle with license plate '" + licensePlate + "'.");
    }
}
