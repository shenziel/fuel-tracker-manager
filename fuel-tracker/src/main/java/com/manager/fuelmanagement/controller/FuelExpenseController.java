package com.manager.fuelmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.manager.fuelmanagement.dto.FuelStats;
import com.manager.fuelmanagement.model.FuelExpense;
import com.manager.fuelmanagement.service.FuelExpenseService;

import java.util.List;

@RestController
@RequestMapping("/api/fuel")
public class FuelExpenseController {
	private final FuelExpenseService service;

    @Autowired
    public FuelExpenseController(FuelExpenseService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<FuelExpense>> getUserExpenses(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        return ResponseEntity.ok(service.getAllExpensesByUser(token));
    }

    @PostMapping
    public ResponseEntity<FuelExpense> addExpense(@RequestBody FuelExpense expense, 
                                                  @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        return ResponseEntity.ok(service.saveExpense(expense, token));
    }
    
    @GetMapping("/consumption")
    public double getAverageConsumption(@RequestHeader("Authorization") String authHeader) {
    	String token = authHeader.substring(7);
        return service.calculateAverageConsumption(token);
    }
    
    @GetMapping("/consumption/last-refuel")
    public FuelStats getConsumptionSinceLastRefuel(@RequestHeader("Authorization") String authHeader) {
    	String token = authHeader.substring(7);
        return service.getStatsSinceLastRefuel(token);
    }
}
