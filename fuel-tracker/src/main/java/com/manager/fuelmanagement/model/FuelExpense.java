package com.manager.fuelmanagement.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "fuel_expenses")
public class FuelExpense {
    @Id
    private String id;
    private double amount; // Liters of fuel
    private double distance; // Kilometers traveled (Optional)
    private double pricePerLiter;
    private double totalCost;
    private LocalDate date;
    private String userName;
    private String licensePlate;
    private boolean fullTank;
    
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
    
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
		this.totalCost = amount * this.pricePerLiter;
	}
	public double getPricePerLiter() {
		return pricePerLiter;
	}
	public void setPricePerLiter(double pricePerLiter) {
		this.pricePerLiter = pricePerLiter;
		this.totalCost = this.amount * pricePerLiter;
	}
	public double getTotalCost() {
		return totalCost;
	}
	public void setTotalCost(double totalCost) {
		this.totalCost = totalCost;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}

	public double getDistance() {
		return distance;
	}

	public void setDistance(double distance) {
		this.distance = distance;
	}

	public boolean isFullTank() {
		return fullTank;
	}

	public void setFullTank(boolean fullTank) {
		this.fullTank = fullTank;
	}

	public String getLicensePlate() {
		return licensePlate;
	}

	public void setLicensePlate(String licensePlate) {
		this.licensePlate = licensePlate;
	}
}
