package com.NIT.Exam1.model;

import com.NIT.Exam1.validation.BeanValidator;

public class Engine {

    private String engineNumber;
    private String engineType;

    public String getEngineNumber() {
        return engineNumber;
    }

    public void setEngineNumber(String engineNumber) {
        this.engineNumber = BeanValidator.requireNonBlank(engineNumber, "engineNumber");
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = BeanValidator.requireNonBlank(engineType, "engineType");
    }

    @Override
    public String toString() {
        return "Engine [engineNumber=" + engineNumber + ", engineType=" + engineType + "]";
    }
}
