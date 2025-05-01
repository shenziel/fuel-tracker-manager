package com.manager.fuelmanagement.service;

import com.manager.fuelmanagement.dto.VehicleWithExpensesDTO;
import com.manager.fuelmanagement.exception.VehicleAccessDeniedException;
import com.manager.fuelmanagement.exception.VehicleNotFoundException;
import com.manager.fuelmanagement.model.FuelExpense;
import com.manager.fuelmanagement.repository.FuelExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.manager.fuelmanagement.model.Vehicle;
import com.manager.fuelmanagement.repository.VehicleRepository;
import com.manager.fuelmanagement.security.JwtUtil;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final FuelExpenseRepository fuelExpenseRepository;
    private final JwtUtil jwtUtil;

    @Autowired
    public VehicleService(VehicleRepository vehicleRepository, FuelExpenseRepository fuelExpenseRepository, JwtUtil jwtUtil) {
        this.vehicleRepository = vehicleRepository;
        this.fuelExpenseRepository = fuelExpenseRepository;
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
    
    public List<VehicleWithExpensesDTO> getVehiclesWithExpensesForUser(String token) {
    	String username = jwtUtil.extractUsername(token);
        List<Vehicle> vehicles = vehicleRepository.findByUserName(username);

        return vehicles.stream().map(vehicle -> {
            List<FuelExpense> expenses = fuelExpenseRepository.findByVehicleLicensePlate(vehicle.getLicensePlate());
            return new VehicleWithExpensesDTO(vehicle, expenses);
        }).toList();
    }

    public Vehicle getVehicleByLicensePlate(String token, String licensePlate) {
        String username = jwtUtil.extractUsername(token);
        Vehicle vehicle = vehicleRepository.findByLicensePlate(licensePlate)
                .orElseThrow(() -> new VehicleNotFoundException(licensePlate));
        if (!vehicle.getUserName().equals(username)) {
            throw new VehicleAccessDeniedException(licensePlate);
        }
        return vehicle;
    }

    public void deleteVehicle(String id) {
    	vehicleRepository.deleteById(id);
    }
}
