package com.NIT.LabTask7.service;

import com.NIT.LabTask7.model.Doctor;
import com.NIT.LabTask7.validation.BeanValidator;
import java.util.Map;

public class Hospital {

    private Map<Integer, Doctor> doctors;

    public Map<Integer, Doctor> getDoctors() {
        return doctors;
    }

    public void setDoctors(Map<Integer, Doctor> doctors) {
        this.doctors = BeanValidator.requireNonEmptyMap(doctors, "doctors");
    }

    public void displayDoctors() {
        for (Map.Entry<Integer, Doctor> entry : doctors.entrySet()) {
            Doctor doctor = entry.getValue();
            System.out.println("Map Key: " + entry.getKey()
                    + ", Doctor ID: " + doctor.getDoctorId()
                    + ", Name: " + doctor.getDoctorName()
                    + ", Specialization: " + doctor.getSpecialization()
                    + ", Experience: " + doctor.getExperience() + " yrs");
        }
    }
}
