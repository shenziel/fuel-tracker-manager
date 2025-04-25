package com.manager.fuelmanagement.repository;

import com.manager.fuelmanagement.model.FuelExpense;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface FuelExpenseRepository extends MongoRepository<FuelExpense, String> {

    @Query("{ 'userName' : ?0 }")
	List<FuelExpense> findByUserName(String userName);
    
    @Query("{ 'userName' : ?0 }")
    List<FuelExpense> findByUserNameOrderByDateDesc(String userName);
    
    @Query("{ 'userId': ?0 }")
    Optional<FuelExpense> findTopByUserNameOrderByDateDesc(String userName);

    @Query("{ 'licensePlate':  ?0 }")
    List<FuelExpense> findByVehicleLicensePlate(String licensePlate);
}
