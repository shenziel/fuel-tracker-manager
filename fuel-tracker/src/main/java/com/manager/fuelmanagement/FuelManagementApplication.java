package com.manager.fuelmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories
public class FuelManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(FuelManagementApplication.class, args);
    }
}
