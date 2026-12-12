package com.NIT.LabTask13.service;

import org.springframework.stereotype.Service;

@Service("cardPaymentService")
public class CardPaymentService implements PaymentService {

    @Override
    public String processPayment() {
        return "Processing Payment Using Card";
    }
}
