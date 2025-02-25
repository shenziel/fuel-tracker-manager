package com.manager.fuelmanagement.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "fuel_expenses")
public class FuelExpense {
    @Id
    private String id;
    private double amount; // Liters of fuel
    private double distance; // Kilometers traveled (Optional)
    private double pricePerLiter;
    private double totalCost;
    private LocalDateTime date;
    private String userName;
    private boolean fullTank;
    
    public FuelExpense() {
        this.date = LocalDateTime.now();
    }

    public FuelExpense(double amount, double pricePerLiter, String userId) {
        this.amount = amount;
        this.pricePerLiter = pricePerLiter;
        this.totalCost = amount * pricePerLiter;
        this.date = LocalDateTime.now();
        this.userName = userId;
    }
    
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public double getPricePerLiter() {
		return pricePerLiter;
	}
	public void setPricePerLiter(double pricePerLiter) {
		this.pricePerLiter = pricePerLiter;
	}
	public double getTotalCost() {
		return totalCost;
	}
	public void setTotalCost(double totalCost) {
		this.totalCost = totalCost;
	}
	public LocalDateTime getDate() {
		return date;
	}
	public void setDate(LocalDateTime date) {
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
}
