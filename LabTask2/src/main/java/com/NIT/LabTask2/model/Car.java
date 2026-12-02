package com.NIT.LabTask2.model;

import com.NIT.LabTask2.validation.BeanValidator;

/**
 * Immutable Car bean populated via Spring XML constructor injection.
 */
public class Car {

    private final int carId;
    private final String model;
    private final double price;

    public Car(int carId, String model, double price) {
        this.carId = BeanValidator.requirePositive(carId, "carId");
        this.model = BeanValidator.requireNonBlank(model, "model");
        this.price = BeanValidator.requireNonNegative(price, "price");
    }

    public int getCarId() {
        return carId;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Car [carId=" + carId + ", model=" + model + ", price=" + price + "]";
    }
}
