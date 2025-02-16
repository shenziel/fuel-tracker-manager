package com.manager.fuelmanagement.repository;

import com.manager.fuelmanagement.model.FuelExpense;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface FuelExpenseRepository extends MongoRepository<FuelExpense, String> {
	List<FuelExpense> findByUserName(String userName);
}
