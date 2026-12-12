package com.NIT.Demo.exception;

/**
 * Thrown when a withdrawal amount exceeds the current account balance.
 */
public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
