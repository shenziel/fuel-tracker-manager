package com.manager.fuelmanagement.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.manager.fuelmanagement.dto.FuelStats;
import com.manager.fuelmanagement.model.FuelExpense;
import com.manager.fuelmanagement.repository.FuelExpenseRepository;
import com.manager.fuelmanagement.security.JwtUtil;

@Service
public class FuelExpenseService {
    private FuelExpenseRepository repository;
    private final JwtUtil jwtUtil;

    @Autowired
    public FuelExpenseService(FuelExpenseRepository repository, JwtUtil jwtUtil) {
        this.repository = repository;
        this.jwtUtil = jwtUtil;
    }
    
    public List<FuelExpense> getAllExpensesByUser(String token) {
        String userName = jwtUtil.extractUsername(token);
        System.out.println("username: " + userName);
        return repository.findByUserNameOrderByDateDesc(userName);
    }
    
    public Optional<FuelExpense> getLastExpense(String userId) {
        return repository.findTopByUserNameOrderByDateDesc(userId);
    }
    
    public FuelExpense saveExpense(FuelExpense expense, String token) {
        String userName = jwtUtil.extractUsername(token);
        System.out.println("username: " + userName);
        expense.setUserName(userName);
        if (expense.getDate() == null) {
            expense.setDate(LocalDate.now());
        }
        return repository.save(expense);
    }
    
    public double calculateAverageConsumption(String token) {
    	String userName = jwtUtil.extractUsername(token);
        System.out.println("username: " + userName);
        List<FuelExpense> expenses = repository.findByUserName(userName);
        
        if (expenses.isEmpty()) {
            return 0.0;
        }

        double totalFuel = 0.0;
        double totalDistance = 0.0;

        for (FuelExpense expense : expenses) {
            totalFuel += expense.getAmount();
            totalDistance += expense.getDistance();
        }

        
        return totalDistance > 0 ? totalDistance / totalFuel : 0.0; // km per liter
    }
    
    public FuelStats getStatsSinceLastRefuel(String token) {
    	String userName = jwtUtil.extractUsername(token);
        System.out.println("username: " + userName);
        List<FuelExpense> expenses = repository.findByUserNameOrderByDateDesc(userName);

        if (expenses.isEmpty()) {
            return new FuelStats(0.0, 0.0);
        }

        double totalFuel = 0.0;
        double totalDistance = 0.0;
        double totalCost = 0.0;

        for (FuelExpense expense : expenses) {
            if (expense.isFullTank()) {
                break;
            }
            totalFuel += expense.getAmount();
            totalDistance += expense.getDistance();
            totalCost += expense.getTotalCost();
        }

        double avgConsumption = totalDistance > 0 ? totalDistance / totalFuel : 0.0; // km per liter
        double costPerKm = totalDistance > 0 ? totalCost / totalDistance : 0.0; // cost per km

        return new FuelStats(avgConsumption, costPerKm);
    }
}
