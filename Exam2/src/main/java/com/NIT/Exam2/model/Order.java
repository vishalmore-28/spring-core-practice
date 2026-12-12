package com.NIT.Exam2.model;

import com.NIT.Exam2.validation.BeanValidator;

public class Order {

    private String orderId;
    private String customerName;
    private String productName;
    private Double amount;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = BeanValidator.requireNonBlank(orderId, "orderId");
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = BeanValidator.requireNonBlank(customerName, "customerName");
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = BeanValidator.requireNonBlank(productName, "productName");
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = BeanValidator.requireNonNegativeDouble(amount, "amount");
    }

    @Override
    public String toString() {
        return "Order [orderId=" + orderId + ", customerName=" + customerName
                + ", productName=" + productName + ", amount=" + amount + "]";
    }
}
