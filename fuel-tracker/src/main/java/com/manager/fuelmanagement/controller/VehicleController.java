package com.manager.fuelmanagement.controller;

import java.util.List;
import java.util.Optional;

import com.manager.fuelmanagement.dto.VehicleWithExpensesDTO;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/api/vehicle")
public class VehicleController {
	private final VehicleService vehicleService;

	public VehicleController(VehicleService service) {
		this.vehicleService = service;
	}

	@PostMapping
	public Vehicle addVehicle(@RequestBody Vehicle vehicle, @RequestHeader("Authorization") String authHeader) {
		String token = authHeader.substring(7);
		return vehicleService.saveVehicle(vehicle, token);
	}

	@GetMapping
	public List<Vehicle> getUserVehicles(@RequestHeader("Authorization") String authHeader) {
		String token = authHeader.substring(7);
		return vehicleService.getUserVehicles(token);
	}

	@GetMapping("/plate/{licensePlate}")
	public ResponseEntity<Vehicle> getVehicleByPlate(@RequestHeader("Authorization") String authHeader,
													 @PathVariable String licensePlate) {
		String token = authHeader.substring(7);
		Vehicle vehicle = vehicleService.getVehicleByLicensePlate(token, licensePlate);

		return ResponseEntity.ok(vehicle);
	}

	@GetMapping("/expenses")
	public ResponseEntity<List<VehicleWithExpensesDTO>> getMyVehiclesWithExpenses(@RequestHeader("Authorization") String authHeader) {
		String token = authHeader.substring(7);
		List<VehicleWithExpensesDTO> data = vehicleService.getVehiclesWithExpensesForUser(token);
		return ResponseEntity.ok(data);
	}

	@GetMapping("/{id}")
	public Optional<Vehicle> getVehicle(@PathVariable String id) {
		return vehicleService.getVehicleById(id);
	}

	@DeleteMapping("/{id}")
	public void deleteVehicle(@PathVariable String id) {
		vehicleService.deleteVehicle(id);
	}
}
