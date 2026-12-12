package com.NIT.Exam3.service;

import com.NIT.Exam3.validation.BeanValidator;
import org.springframework.stereotype.Service;

@Service("creditCard")
public class CreditCard implements PaymentService {

    @Override
    public String processPayment(double amount) {
        double valid = BeanValidator.requirePositiveAmount(amount);
        return "Paid Rs." + valid + " via Credit Card";
    }
}
