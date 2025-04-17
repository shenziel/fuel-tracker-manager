package com.manager.fuelmanagement.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "vehicles")
public class Vehicle {
    @Id
    private String id;
    private String userName; // To associate the vehicle with a user
    private String make;
    private String model;
    private String type;
    private int year;
    private double kilometrage; // kilometrage in km
    @Indexed(unique = true)
    private String licensePlate;

    // Constructors
    public Vehicle() {}

    public Vehicle(String userName, String make, String model, int year, double kilometrage, String licensePlate, String type) {
        this.userName = userName;
        this.make = make;
        this.model = model;
        this.year = year;
        this.kilometrage = kilometrage;
        this.licensePlate = licensePlate;
        this.type = type;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public double getKilometrage() { return kilometrage; }
    public void setKilometrage(double mileage) { this.kilometrage = mileage; }

    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
}
