package com.NIT.LabTask1.model;

import com.NIT.LabTask1.validation.BeanValidator;

/**
 * Product domain bean configured via Spring XML setter injection.
 */
public class Product {

    private int productId;
    private String productName;
    private double price;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = BeanValidator.requirePositive(productId, "productId");
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = BeanValidator.requireNonBlank(productName, "productName");
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = BeanValidator.requireNonNegative(price, "price");
    }

    @Override
    public String toString() {
        return "Product [productId=" + productId + ", productName=" + productName + ", price=" + price + "]";
    }
}
