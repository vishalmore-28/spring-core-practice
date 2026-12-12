package com.NIT.ClassTask.service;

import java.util.Objects;

/**
 * Coordinates verified payment execution against a selected IPayment strategy.
 */
public class ShoppingPayment {

    private final IPayment payment;

    public ShoppingPayment(IPayment payment) {
        this.payment = Objects.requireNonNull(payment, "payment strategy must not be null");
    }

    public String checkout(double amount) {
        return payment.processPayment(amount);
    }
}
