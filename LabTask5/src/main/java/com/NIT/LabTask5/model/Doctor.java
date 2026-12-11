package com.NIT.LabTask5.model;

import com.NIT.LabTask5.validation.BeanValidator;

/**
 * Doctor dependency bean autowired by type into Hospital.
 */
public class Doctor {

    private String doctorName;
    private String specialization;

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = BeanValidator.requireNonBlank(doctorName, "doctorName");
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = BeanValidator.requireNonBlank(specialization, "specialization");
    }

    @Override
    public String toString() {
        return "Doctor [doctorName=" + doctorName + ", specialization=" + specialization + "]";
    }
}
