package com.manager.fuelmanagement.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.manager.fuelmanagement.model.BlacklistedToken;

import java.time.Instant;
import java.util.List;

public interface BlacklistedTokenRepository extends MongoRepository<BlacklistedToken, String> {
    List<BlacklistedToken> findByExpiryDateAfter(Instant now);
}
