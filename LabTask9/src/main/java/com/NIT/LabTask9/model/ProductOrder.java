package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class ProductOrder {

    private String orderId;
    private String productName;
    private int quantity;
    private Double price;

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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = BeanValidator.requirePositiveInt(quantity, "quantity");
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = BeanValidator.requireNonNegativeDouble(price, "price");
    }

    @Override
    public String toString() {
        return "ProductOrder [orderId=" + orderId + ", productName=" + productName
                + ", quantity=" + quantity + ", price=" + price + "]";
    }
}
