package com.NIT.LabTask3.model;

import com.NIT.LabTask3.validation.BeanValidator;

/**
 * Doctor bean combining required constructor injection with optional setter injection.
 */
public class Doctor {

    private final int doctorId;
    private final String doctorName;
    private String specialization;
    private String hospitalName;

    public Doctor(int doctorId, String doctorName) {
        this.doctorId = BeanValidator.requirePositive(doctorId, "doctorId");
        this.doctorName = BeanValidator.requireNonBlank(doctorName, "doctorName");
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = BeanValidator.requireNonBlank(specialization, "specialization");
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = BeanValidator.requireNonBlank(hospitalName, "hospitalName");
    }

    @Override
    public String toString() {
        return "Doctor [doctorId=" + doctorId + ", doctorName=" + doctorName
                + ", specialization=" + specialization + ", hospitalName=" + hospitalName + "]";
    }
}
