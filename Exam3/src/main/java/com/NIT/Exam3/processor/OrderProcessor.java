package com.NIT.Exam3.processor;

import com.NIT.Exam3.service.PaymentService;
import com.NIT.Exam3.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * Processes orders using a qualified PaymentService strategy.
 */
@Component("orderProcessor")
public class OrderProcessor {

    private final PaymentService paymentService;

    @Autowired
    public OrderProcessor(@Qualifier("upi") PaymentService paymentService) {
        this.paymentService = BeanValidator.requireNonNull(paymentService, "paymentService");
    }

    public String processOrder(String orderId, double amount) {
        String validOrderId = BeanValidator.requireNonBlank(orderId, "orderId");
        double validAmount = BeanValidator.requirePositiveAmount(amount);
        String receipt = paymentService.processPayment(validAmount);
        return "Order " + validOrderId + " | " + receipt
                + " | Strategy=" + paymentService.getClass().getSimpleName();
    }
}
