package com.manager.fuelmanagement.dto;

import lombok.Getter;

@Getter
public class FuelStats {
    private final double avgConsumption; // km per liter
    private final double costPerKm; // cost per km

    public FuelStats(double avgConsumption, double costPerKm) {
        this.avgConsumption = avgConsumption;
        this.costPerKm = costPerKm;
    }

}
