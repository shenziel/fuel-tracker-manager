package com.manager.fuelmanagement.controller;

import org.springframework.web.bind.annotation.*;

import com.manager.fuelmanagement.model.Vehicle;
import com.manager.fuelmanagement.service.VehicleService;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle, @RequestHeader("Authorization") String authHeader) {
    	String token = authHeader.substring(7);
        return service.saveVehicle(vehicle, token);
    }

    @GetMapping
    public List<Vehicle> getUserVehicles(@RequestHeader("Authorization") String authHeader) {
    	String token = authHeader.substring(7);
        return service.getUserVehicles(token);
    }

    @GetMapping("/{id}")
    public Optional<Vehicle> getVehicle(@PathVariable String id) {
        return service.getVehicleById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable String id) {
        service.deleteVehicle(id);
    }
}
