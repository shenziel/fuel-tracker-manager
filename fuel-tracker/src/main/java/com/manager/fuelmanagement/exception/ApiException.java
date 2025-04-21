package com.manager.fuelmanagement.exception;

import lombok.Getter;

@Getter
public abstract class ApiException extends RuntimeException {
    private final String type;

    public ApiException(String message, String type) {
        super(message);
        this.type = type;
    }

}
