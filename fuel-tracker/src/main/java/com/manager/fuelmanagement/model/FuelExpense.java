package com.manager.fuelmanagement.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "fuel_expenses")
public class FuelExpense {
    @Id
    private String id;
    private double amount;
    private double pricePerLiter;
    private double totalCost;
    private LocalDateTime date;
    private String userName;
    
    public FuelExpense() {
        this.date = LocalDateTime.now(); // Default to current timestamp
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
	public String getUserId() {
		return userName;
	}
	public void setUserId(String userId) {
		this.userName = userId;
	}
}
