package com.NIT.Demo.exception;

/**
 * Thrown when a deposit or withdrawal amount is zero or negative.
 */
public class InvalidAmountException extends RuntimeException {

    public InvalidAmountException(String message) {
        super(message);
    }
}
