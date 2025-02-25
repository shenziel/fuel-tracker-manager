package com.manager.fuelmanagement.dto;

public class FuelStats {
    private double avgConsumption; // km per liter
    private double costPerKm; // cost per km

    public FuelStats(double avgConsumption, double costPerKm) {
        this.avgConsumption = avgConsumption;
        this.costPerKm = costPerKm;
    }

    public double getAvgConsumption() {
        return avgConsumption;
    }

    public double getCostPerKm() {
        return costPerKm;
    }
}
