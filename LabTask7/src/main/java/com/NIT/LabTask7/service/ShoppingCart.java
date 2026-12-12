package com.NIT.LabTask7.service;

import com.NIT.LabTask7.model.Product;
import com.NIT.LabTask7.validation.BeanValidator;
import java.util.List;

public class ShoppingCart {

    private List<Product> products;

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = BeanValidator.requireNonEmptyCollection(products, "products");
    }

    public void displayProducts() {
        for (Product product : products) {
            System.out.println("Product ID: " + product.getProductId()
                    + ", Name: " + product.getProductName()
                    + ", Category: " + product.getCategory()
                    + ", Price: " + product.getPrice());
        }
    }
}
