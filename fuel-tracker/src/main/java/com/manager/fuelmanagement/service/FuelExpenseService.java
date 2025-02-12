package com.manager.fuelmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.manager.fuelmanagement.model.FuelExpense;
import com.manager.fuelmanagement.repository.FuelExpenseRepository;

@Service
public class FuelExpenseService {
    @Autowired
    private FuelExpenseRepository repository;

    public List<FuelExpense> getAllExpenses() {
        return repository.findAll();
    }
    
    public FuelExpense saveExpense(FuelExpense expense) {
        return repository.save(expense);
    }
}
