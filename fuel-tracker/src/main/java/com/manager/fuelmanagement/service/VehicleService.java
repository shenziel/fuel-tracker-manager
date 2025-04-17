package com.manager.fuelmanagement.service;

import org.springframework.stereotype.Service;

import com.manager.fuelmanagement.model.Vehicle;
import com.manager.fuelmanagement.repository.VehicleRepository;
import com.manager.fuelmanagement.security.JwtUtil;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final JwtUtil jwtUtil;

    public VehicleService(VehicleRepository vehicleRepository, JwtUtil jwtUtil) {
        this.vehicleRepository = vehicleRepository;
        this.jwtUtil = jwtUtil;
    }

    public Vehicle saveVehicle(Vehicle vehicle, String token) {
    	String userName = jwtUtil.extractUsername(token);
        vehicle.setUserName(userName); // Associate vehicle with the logged-in user
        if (vehicleRepository.findByUserNameAndLicensePlate(vehicle.getUserName(), vehicle.getLicensePlate()).isPresent()) {
            throw new IllegalStateException("Vehicle with this license plate already exists for this user.");
        }
        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getUserVehicles(String token) {
    	String userName = jwtUtil.extractUsername(token);
        return vehicleRepository.findByUserName(userName);
    }

    public Optional<Vehicle> getVehicleById(String id) {
        return vehicleRepository.findById(id);
    }
    
    public Optional<Vehicle> getVehicleByUserNameAndLicensePlate(String token, String licensePlate) {
    	String userName = jwtUtil.extractUsername(token);
        return vehicleRepository.findByUserNameAndLicensePlate(userName, licensePlate);
    }

    public void deleteVehicle(String id) {
    	vehicleRepository.deleteById(id);
    }
}
