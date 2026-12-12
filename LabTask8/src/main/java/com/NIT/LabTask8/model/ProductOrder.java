package com.NIT.LabTask8.model;

import com.NIT.LabTask8.validation.BeanValidator;

public class ProductOrder {

    private int orderId;
    private String productName;
    private String customerName;
    private double price;

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = BeanValidator.requirePositiveInt(orderId, "orderId");
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = BeanValidator.requireNonBlank(productName, "productName");
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = BeanValidator.requireNonBlank(customerName, "customerName");
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = BeanValidator.requirePositiveDouble(price, "price");
    }

    @Override
    public String toString() {
        return "ProductOrder [orderId=" + orderId + ", productName=" + productName
                + ", customerName=" + customerName + ", price=" + price + "]";
    }
}
