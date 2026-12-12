package com.NIT.LabTask13.service;

import org.springframework.stereotype.Service;

@Service("upiPaymentService")
public class UpiPaymentService implements PaymentService {

    @Override
    public String processPayment() {
        return "Processing Payment Using UPI";
    }
}
