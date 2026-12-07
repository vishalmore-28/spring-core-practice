package com.NIT.LabTask4.model;

import com.NIT.LabTask4.validation.BeanValidator;

/**
 * Doctor dependency bean autowired by type into Hospital.
 */
public class Doctor {

    private int doctorId;
    private String doctorName;
    private String specialization;

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = BeanValidator.requirePositive(doctorId, "doctorId");
    }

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
        return "Doctor [doctorId=" + doctorId + ", doctorName=" + doctorName + ", specialization=" + specialization + "]";
    }
}
