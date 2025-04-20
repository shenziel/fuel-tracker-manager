package com.manager.fuelmanagement.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Setter
@Getter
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

}
