package com.NIT.LabTask13.manager;

import com.NIT.LabTask13.service.PaymentService;
import com.NIT.LabTask13.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class FoodOrder {

    private PaymentService paymentService;

    @Autowired
    @Qualifier("upiPaymentService")
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = BeanValidator.requireNonNull(paymentService, "paymentService");
    }

    public String makePayment() {
        return "Selected Payment Mode: UPI | "
                + BeanValidator.requireNonNull(paymentService, "paymentService").processPayment();
    }
}
