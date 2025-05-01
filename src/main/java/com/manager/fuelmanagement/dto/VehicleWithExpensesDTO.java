package com.manager.fuelmanagement.dto;

import com.manager.fuelmanagement.model.FuelExpense;
import com.manager.fuelmanagement.model.Vehicle;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

public class VehicleWithExpensesDTO {
    @Setter
    @Getter
    private String licensePlate;
    @Setter
    @Getter
    private String make;
    @Setter
    @Getter
    private String model;
    @Setter
    @Getter
    private double mileage;
    @Setter
    @Getter
    private List<FuelExpense> expenses;
    public VehicleWithExpensesDTO(Vehicle vehicle, List<FuelExpense> expenses) {
        this.licensePlate = vehicle.getLicensePlate();
        this.make = vehicle.getMake();
        this.model = vehicle.getModel();
        this.mileage = vehicle.getKilometrage();
        this.expenses = expenses;
    }
}
