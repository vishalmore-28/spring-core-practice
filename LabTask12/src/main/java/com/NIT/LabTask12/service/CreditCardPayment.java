package com.NIT.LabTask12.service;

public class CreditCardPayment implements PaymentService {

    @Override
    public String makePayment() {
        return "Payment done using Credit Card";
    }
}
