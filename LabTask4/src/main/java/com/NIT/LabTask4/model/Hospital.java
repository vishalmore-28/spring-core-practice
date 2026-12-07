package com.NIT.LabTask4.model;

import com.NIT.LabTask4.validation.BeanValidator;

/**
 * Hospital bean autowired with Doctor via XML autowire="byType".
 */
public class Hospital {

    private String hospitalName;
    private String patientName;
    private Doctor doctor;

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = BeanValidator.requireNonBlank(hospitalName, "hospitalName");
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = BeanValidator.requireNonBlank(patientName, "patientName");
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = BeanValidator.requireNonNull(doctor, "doctor");
    }

    @Override
    public String toString() {
        return "Hospital [hospitalName=" + hospitalName + ", patientName=" + patientName + ", doctor=" + doctor + "]";
    }
}
