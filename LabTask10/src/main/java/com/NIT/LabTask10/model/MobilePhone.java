package com.NIT.LabTask10.model;

import com.NIT.LabTask10.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Value;

public class MobilePhone {

    private String brand;
    private String model;
    private double price;
    private String operatingSystem;
    private String storage;

    public String getBrand() {
        return brand;
    }

    @Value("${mob.brand}")
    public void setBrand(String brand) {
        this.brand = BeanValidator.requireNonBlank(brand, "brand");
    }

    public String getModel() {
        return model;
    }

    @Value("${mob.model}")
    public void setModel(String model) {
        this.model = BeanValidator.requireNonBlank(model, "model");
    }

    public double getPrice() {
        return price;
    }

    @Value("${mob.price}")
    public void setPrice(double price) {
        this.price = BeanValidator.requireNonNegativeDouble(price, "price");
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    @Value("${mob.os}")
    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = BeanValidator.requireNonBlank(operatingSystem, "operatingSystem");
    }

    public String getStorage() {
        return storage;
    }

    @Value("${mob.storage}")
    public void setStorage(String storage) {
        this.storage = BeanValidator.requireNonBlank(storage, "storage");
    }

    @Override
    public String toString() {
        return "MobilePhone [brand=" + brand + ", model=" + model + ", price=" + price
                + ", operatingSystem=" + operatingSystem + ", storage=" + storage + "]";
    }
}
