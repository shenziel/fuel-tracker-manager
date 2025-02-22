package com.manager.fuelmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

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
    
    public List<FuelExpense> getExpensesForUser(String token) {
        String userName = jwtUtil.extractUsername(token); // ✅ Get logged-in user ID
        System.out.println("username: " + userName);
        return repository.findByUserName(userName); // ✅ Fetch only user's expenses
    }
    
    public FuelExpense saveExpense(FuelExpense expense, String token) {
        String userName = jwtUtil.extractUsername(token); // ✅ Get logged-in user ID
        System.out.println("username: " + userName);
        expense.setUserId(userName); // ✅ Save expense with user ID
        return repository.save(expense);
    }
}
