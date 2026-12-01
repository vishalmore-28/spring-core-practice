package com.NIT.LabTask1.model;

import com.NIT.LabTask1.validation.BeanValidator;

/**
 * Mobile domain bean configured via Spring XML setter injection.
 */
public class Mobile {

    private int mobileId;
    private String brand;
    private double price;

    public int getMobileId() {
        return mobileId;
    }

    public void setMobileId(int mobileId) {
        this.mobileId = BeanValidator.requirePositive(mobileId, "mobileId");
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = BeanValidator.requireNonBlank(brand, "brand");
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = BeanValidator.requireNonNegative(price, "price");
    }

    @Override
    public String toString() {
        return "Mobile [mobileId=" + mobileId + ", brand=" + brand + ", price=" + price + "]";
    }
}
