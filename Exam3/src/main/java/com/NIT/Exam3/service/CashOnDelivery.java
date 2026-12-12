package com.NIT.Exam3.service;

import com.NIT.Exam3.validation.BeanValidator;
import org.springframework.stereotype.Service;

@Service("cashOnDelivery")
public class CashOnDelivery implements PaymentService {

    @Override
    public String processPayment(double amount) {
        double valid = BeanValidator.requirePositiveAmount(amount);
        return "Confirmed Rs." + valid + " via Cash On Delivery";
    }
}
