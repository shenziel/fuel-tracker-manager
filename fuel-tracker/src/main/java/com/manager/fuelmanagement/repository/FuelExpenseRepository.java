package com.manager.fuelmanagement.repository;

import com.manager.fuelmanagement.model.FuelExpense;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FuelExpenseRepository extends MongoRepository<FuelExpense, String> {
}
