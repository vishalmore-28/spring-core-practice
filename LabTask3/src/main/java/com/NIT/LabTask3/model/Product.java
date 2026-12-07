package com.NIT.LabTask3.model;

import com.NIT.LabTask3.validation.BeanValidator;

/**
 * Product bean combining required constructor injection with optional setter injection.
 */
public class Product {

    private int productId;
    private String productName;
    private String category;
    private Double price;
    private String brand;

    public Product(int productId, String productName) {
        this.productId = BeanValidator.requirePositive(productId, "productId");
        this.productName = BeanValidator.requireNonBlank(productName, "productName");
    }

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
        this.price = BeanValidator.requireNonNegative(price, "price");
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = BeanValidator.requireNonBlank(brand, "brand");
    }

    @Override
    public String toString() {
        return "Product [productId=" + productId + ", productName=" + productName
                + ", category=" + category + ", price=" + price + ", brand=" + brand + "]";
    }
}
