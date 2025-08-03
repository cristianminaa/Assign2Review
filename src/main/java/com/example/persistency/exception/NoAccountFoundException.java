package com.example.persistency.exception;

import jakarta.validation.constraints.Null;

public class NoAccountFoundException extends Exception{
    private long AccountId;
    public NoAccountFoundException(long AccountId) {
        super(String.format("Account is not found with id : '%s'", AccountId));
    }
}