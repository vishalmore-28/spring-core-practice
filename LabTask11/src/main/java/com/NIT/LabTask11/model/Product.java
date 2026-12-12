package com.NIT.LabTask11.model;

import com.NIT.LabTask11.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Value;

public class Product {

    private int productId;
    private String productName;
    private String category;
    private double price;
    private String brand;
    private int stock;

    public int getProductId() {
        return productId;
    }

    @Value("${productId}")
    public void setProductId(int productId) {
        this.productId = BeanValidator.requirePositiveInt(productId, "productId");
    }

    public String getProductName() {
        return productName;
    }

    @Value("${productName}")
    public void setProductName(String productName) {
        this.productName = BeanValidator.requireNonBlank(productName, "productName");
    }

    public String getCategory() {
        return category;
    }

    @Value("${category}")
    public void setCategory(String category) {
        this.category = BeanValidator.requireNonBlank(category, "category");
    }

    public double getPrice() {
        return price;
    }

    @Value("${price}")
    public void setPrice(double price) {
        this.price = BeanValidator.requireNonNegativeDouble(price, "price");
    }

    public String getBrand() {
        return brand;
    }

    @Value("${brand}")
    public void setBrand(String brand) {
        this.brand = BeanValidator.requireNonBlank(brand, "brand");
    }

    public int getStock() {
        return stock;
    }

    @Value("${stock}")
    public void setStock(int stock) {
        this.stock = BeanValidator.requireNonNegativeInt(stock, "stock");
    }

    @Override
    public String toString() {
        return "Product [productId=" + productId + ", productName=" + productName
                + ", category=" + category + ", price=" + price
                + ", brand=" + brand + ", stock=" + stock + "]";
    }
}
