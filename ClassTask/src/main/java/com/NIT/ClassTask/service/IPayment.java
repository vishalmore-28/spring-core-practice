package com.NIT.ClassTask.service;

/**
 * Strategy contract for payment verification and processing.
 */
public interface IPayment {

    boolean verifyPayment();

    String processPayment(double amount);
}
