package com.NIT.Exam2.model;

import com.NIT.Exam2.validation.BeanValidator;

public class Cab {

    private String cabId;
    private String driverName;
    private String cabType;
    private String ratePerKm;

    public Cab() {
    }

    public Cab(String cabId, String driverName, String cabType, String ratePerKm) {
        setCabId(cabId);
        setDriverName(driverName);
        setCabType(cabType);
        setRatePerKm(ratePerKm);
    }

    public String getCabId() {
        return cabId;
    }

    public void setCabId(String cabId) {
        this.cabId = BeanValidator.requireNonBlank(cabId, "cabId");
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = BeanValidator.requireNonBlank(driverName, "driverName");
    }

    public String getCabType() {
        return cabType;
    }

    public void setCabType(String cabType) {
        this.cabType = BeanValidator.requireNonBlank(cabType, "cabType");
    }

    public String getRatePerKm() {
        return ratePerKm;
    }

    public void setRatePerKm(String ratePerKm) {
        this.ratePerKm = BeanValidator.requireNonBlank(ratePerKm, "ratePerKm");
    }

    @Override
    public String toString() {
        return "Cab [cabId=" + cabId + ", driverName=" + driverName
                + ", cabType=" + cabType + ", ratePerKm=" + ratePerKm + "]";
    }
}
