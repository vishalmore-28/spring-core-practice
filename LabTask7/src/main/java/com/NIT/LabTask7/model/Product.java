package com.NIT.LabTask7.model;

import com.NIT.LabTask7.validation.BeanValidator;

public class Product {

    private Integer productId;
    private String productName;
    private String category;
    private Double price;

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = BeanValidator.requirePositiveInt(productId, "productId");
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = BeanValidator.requireNonBlank(productName, "productName");
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = BeanValidator.requireNonBlank(category, "category");
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = BeanValidator.requireNonNegativeDouble(price, "price");
    }

    @Override
    public String toString() {
        return "Product [productId=" + productId + ", productName=" + productName
                + ", category=" + category + ", price=" + price + "]";
    }
}
