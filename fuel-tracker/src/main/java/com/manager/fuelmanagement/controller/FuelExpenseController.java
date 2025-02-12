package com.manager.fuelmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.manager.fuelmanagement.model.FuelExpense;
import com.manager.fuelmanagement.service.FuelExpenseService;

import java.util.List;

@RestController
@RequestMapping("/api/fuel")
public class FuelExpenseController {
    @Autowired
    private FuelExpenseService service;

    @GetMapping
    public List<FuelExpense> getAllExpenses() {
        return service.getAllExpenses();
    }

    @PostMapping
    public FuelExpense addExpense(@RequestBody FuelExpense expense) {
        return service.saveExpense(expense);
    }
}
