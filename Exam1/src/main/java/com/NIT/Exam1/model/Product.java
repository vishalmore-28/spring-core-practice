package com.NIT.Exam1.model;

import com.NIT.Exam1.validation.BeanValidator;

public class Product {

    private final String productId;
    private final String productName;
    private final Double price;

    public Product(String productId, String productName, Double price) {
        this.productId = BeanValidator.requireNonBlank(productId, "productId");
        this.productName = BeanValidator.requireNonBlank(productName, "productName");
        this.price = BeanValidator.requireNonNegativeDouble(price, "price");
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public Double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product [productId=" + productId + ", productName=" + productName + ", price=" + price + "]";
    }
}
