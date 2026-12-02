package com.NIT.LabTask2.model;

import com.NIT.LabTask2.validation.BeanValidator;

/**
 * Immutable Mobile bean populated via Spring XML constructor injection.
 */
public class Mobile {

    private final int mobileId;
    private final String brand;
    private final Double price;

    public Mobile(int mobileId, String brand, Double price) {
        this.mobileId = BeanValidator.requirePositive(mobileId, "mobileId");
        this.brand = BeanValidator.requireNonBlank(brand, "brand");
        this.price = BeanValidator.requireNonNegative(price, "price");
    }

    public int getMobileId() {
        return mobileId;
    }

    public String getBrand() {
        return brand;
    }

    public Double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Mobile [mobileId=" + mobileId + ", brand=" + brand + ", price=" + price + "]";
    }
}
