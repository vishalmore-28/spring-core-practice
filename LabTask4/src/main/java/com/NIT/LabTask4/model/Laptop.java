package com.NIT.LabTask4.model;

import com.NIT.LabTask4.validation.BeanValidator;

/**
 * Laptop bean autowired with Processor via XML autowire="byName".
 */
public class Laptop {

    private int laptopId;
    private String brand;
    private Processor processor;

    public int getLaptopId() {
        return laptopId;
    }

    public void setLaptopId(int laptopId) {
        this.laptopId = BeanValidator.requirePositive(laptopId, "laptopId");
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = BeanValidator.requireNonBlank(brand, "brand");
    }

    public Processor getProcessor() {
        return processor;
    }

    public void setProcessor(Processor processor) {
        this.processor = BeanValidator.requireNonNull(processor, "processor");
    }

    @Override
    public String toString() {
        return "Laptop [laptopId=" + laptopId + ", brand=" + brand + ", processor=" + processor + "]";
    }
}
