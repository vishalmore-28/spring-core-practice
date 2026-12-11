package com.NIT.LabTask5.model;

import com.NIT.LabTask5.validation.BeanValidator;

/**
 * Order bean receiving a Payment collaborator via Spring XML byName autowiring.
 */
public class Order {

    private String orderId;
    private String productName;
    private Payment payment;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = BeanValidator.requireNonBlank(orderId, "orderId");
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = BeanValidator.requireNonBlank(productName, "productName");
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = BeanValidator.requireNonNull(payment, "payment");
    }

    @Override
    public String toString() {
        return "Order [orderId=" + orderId + ", productName=" + productName + ", payment=" + payment + "]";
    }
}
