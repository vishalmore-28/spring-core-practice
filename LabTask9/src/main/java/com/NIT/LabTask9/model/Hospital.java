package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class Hospital {

    private String hospitalId;
    private String hospitalName;
    private String location;

    public String getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(String hospitalId) {
        this.hospitalId = BeanValidator.requireNonBlank(hospitalId, "hospitalId");
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = BeanValidator.requireNonBlank(hospitalName, "hospitalName");
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = BeanValidator.requireNonBlank(location, "location");
    }

    @Override
    public String toString() {
        return "Hospital [hospitalId=" + hospitalId + ", hospitalName=" + hospitalName
                + ", location=" + location + "]";
    }
}
