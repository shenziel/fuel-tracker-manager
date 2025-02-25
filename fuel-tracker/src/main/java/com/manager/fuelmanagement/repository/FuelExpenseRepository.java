package com.manager.fuelmanagement.repository;

import com.manager.fuelmanagement.model.FuelExpense;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface FuelExpenseRepository extends MongoRepository<FuelExpense, String> {

    @Query("{ 'userName' : ?0 }")
	List<FuelExpense> findByUserName(String userName);
    
    List<FuelExpense> findByUserIdOrderByDateDesc(String userId);
}
