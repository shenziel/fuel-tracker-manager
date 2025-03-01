package com.manager.fuelmanagement.service;

import org.springframework.stereotype.Service;

import com.manager.fuelmanagement.model.Vehicle;
import com.manager.fuelmanagement.repository.VehicleRepository;
import com.manager.fuelmanagement.security.JwtUtil;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    private final VehicleRepository repository;
    private final JwtUtil jwtUtil;

    public VehicleService(VehicleRepository repository, JwtUtil jwtUtil) {
        this.repository = repository;
        this.jwtUtil = jwtUtil;
    }

    public Vehicle saveVehicle(Vehicle vehicle, String token) {
    	String userName = jwtUtil.extractUsername(token);
        vehicle.setUserName(userName); // Associate vehicle with the logged-in user
        return repository.save(vehicle);
    }

    public List<Vehicle> getUserVehicles(String token) {
    	String userName = jwtUtil.extractUsername(token);
        return repository.findByUserName(userName);
    }

    public Optional<Vehicle> getVehicleById(String id) {
        return repository.findById(id);
    }

    public void deleteVehicle(String id) {
        repository.deleteById(id);
    }
}
