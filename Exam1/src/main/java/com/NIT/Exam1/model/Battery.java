package com.NIT.Exam1.model;

import com.NIT.Exam1.validation.BeanValidator;

public class Battery {

    private String batteryCapacity;
    private String batteryType;

    public String getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(String batteryCapacity) {
        this.batteryCapacity = BeanValidator.requireNonBlank(batteryCapacity, "batteryCapacity");
    }

    public String getBatteryType() {
        return batteryType;
    }

    public void setBatteryType(String batteryType) {
        this.batteryType = BeanValidator.requireNonBlank(batteryType, "batteryType");
    }

    @Override
    public String toString() {
        return "Battery [batteryCapacity=" + batteryCapacity + ", batteryType=" + batteryType + "]";
    }
}
