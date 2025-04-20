package com.manager.fuelmanagement.model;

import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Getter
@Document(collection = "blacklisted_tokens")
public class BlacklistedToken {
    @Id
    private String token;
    private final Date expiryDate;

    public BlacklistedToken(String token, Date expiryDate) {
        this.token = token;
        this.expiryDate = expiryDate;
    }

}