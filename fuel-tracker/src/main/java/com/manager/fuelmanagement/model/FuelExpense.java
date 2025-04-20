package com.manager.fuelmanagement.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "fuel_expenses")
public class FuelExpense {
    @Id
    private String id;
    @Getter
    private double amount; // Liters of fuel
    @Getter
    private double distance; // Kilometers traveled (Optional)
    @Getter
    private double pricePerLiter;
    @Setter
    @Getter
    private double totalCost;
    @Setter
    @Getter
    private LocalDate date;
    @Setter
    @Getter
    private String userName;
    @Setter
    @Getter
    private String licensePlate;
    @Setter
    @Getter
    private boolean fullTank;
    @Setter
    @Getter
    private double kilometrage;
    
    public FuelExpense() {
        this.date = LocalDate.now();
    }

    public FuelExpense(double amount, double pricePerLiter, String userName, double distance, boolean fullTank, String licensePlate) {
        this.amount = amount;
        this.pricePerLiter = pricePerLiter;
        this.totalCost = amount * pricePerLiter;
        this.distance = distance;
        this.fullTank = fullTank;
        this.userName = userName;
        this.licensePlate = licensePlate;
        this.date = date != null ? date : LocalDate.now();
    }

    public void setAmount(double amount) {
		this.amount = amount;
		this.totalCost = amount * this.pricePerLiter;
	}

    public void setPricePerLiter(double pricePerLiter) {
		this.pricePerLiter = pricePerLiter;
		this.totalCost = this.amount * pricePerLiter;
	}
}
