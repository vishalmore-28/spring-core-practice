package com.NIT.LabTask5.model;

import com.NIT.LabTask5.validation.BeanValidator;

/**
 * Hospital bean receiving a Doctor collaborator via Spring XML byType autowiring.
 */
public class Hospital {

    private String hospitalName;
    private Doctor doctor;

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = BeanValidator.requireNonBlank(hospitalName, "hospitalName");
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = BeanValidator.requireNonNull(doctor, "doctor");
    }

    @Override
    public String toString() {
        return "Hospital [hospitalName=" + hospitalName + ", doctor=" + doctor + "]";
    }
}
