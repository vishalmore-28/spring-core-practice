package com.NIT.Exam1.model;

import com.NIT.Exam1.validation.BeanValidator;

public class Car {

    private String carName;
    private Engine engine;

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = BeanValidator.requireNonBlank(carName, "carName");
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = BeanValidator.requireNonNull(engine, "engine");
    }

    @Override
    public String toString() {
        return "Car [carName=" + carName + ", engine=" + engine + "]";
    }
}
