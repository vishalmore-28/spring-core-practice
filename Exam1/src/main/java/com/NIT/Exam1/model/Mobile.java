package com.NIT.Exam1.model;

import com.NIT.Exam1.validation.BeanValidator;

public class Mobile {

    private String mobileName;
    private Battery battery;

    public String getMobileName() {
        return mobileName;
    }

    public void setMobileName(String mobileName) {
        this.mobileName = BeanValidator.requireNonBlank(mobileName, "mobileName");
    }

    public Battery getBattery() {
        return battery;
    }

    public void setBattery(Battery battery) {
        this.battery = BeanValidator.requireNonNull(battery, "battery");
    }

    @Override
    public String toString() {
        return "Mobile [mobileName=" + mobileName + ", battery=" + battery + "]";
    }
}
