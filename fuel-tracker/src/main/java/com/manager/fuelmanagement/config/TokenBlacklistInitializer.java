package com.manager.fuelmanagement.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.manager.fuelmanagement.model.BlacklistedToken;
import com.manager.fuelmanagement.repository.BlacklistedTokenRepository;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Component
public class TokenBlacklistInitializer {

    private final BlacklistedTokenRepository tokenRepository;

    public TokenBlacklistInitializer(BlacklistedTokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void blacklistActiveTokens() {
        List<BlacklistedToken> activeTokens = tokenRepository.findByExpiryDateAfter(Date.from(Instant.now()));

        if (!activeTokens.isEmpty()) {
            System.out.println("Blacklisting " + activeTokens.size() + " active tokens...");
        } else {
            System.out.println("No active tokens to blacklist.");
        }
    }
}
