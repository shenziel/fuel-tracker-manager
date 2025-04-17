package com.manager.fuelmanagement.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manager.fuelmanagement.model.Vehicle;
import com.manager.fuelmanagement.service.VehicleService;

@CrossOrigin(origins = "*")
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

	@GetMapping("/by-plate")
	public Vehicle getVehicleByPlate(@RequestHeader("Authorization") String authHeader,
			@RequestBody String licensePlate) {
		String token = authHeader.substring(7);
		return service.getVehicleByUserNameAndLicensePlate(token, licensePlate).get();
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
