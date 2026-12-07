package com.NIT.LabTask4.model;

import com.NIT.LabTask4.validation.BeanValidator;

/**
 * Payment dependency bean autowired by type into Order.
 */
public class Payment {

    private String paymentId;
    private String paymentMode;

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = BeanValidator.requireNonBlank(paymentId, "paymentId");
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = BeanValidator.requireNonBlank(paymentMode, "paymentMode");
    }

    @Override
    public String toString() {
        return "Payment [paymentId=" + paymentId + ", paymentMode=" + paymentMode + "]";
    }
}
