package com.manager.fuelmanagement.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.manager.fuelmanagement.model.Vehicle;

import java.util.List;

public interface VehicleRepository extends MongoRepository<Vehicle, String> {
    List<Vehicle> findByUserName(String userName);
}
