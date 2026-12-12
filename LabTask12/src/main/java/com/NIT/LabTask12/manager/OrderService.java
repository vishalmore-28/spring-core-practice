package com.NIT.LabTask12.manager;

import com.NIT.LabTask12.service.PaymentService;
import com.NIT.LabTask12.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class OrderService {

    private PaymentService paymentService;

    @Autowired
    @Qualifier("upiPayment")
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = BeanValidator.requireNonNull(paymentService, "paymentService");
    }

    public String makePayment() {
        return BeanValidator.requireNonNull(paymentService, "paymentService").makePayment();
    }
}
