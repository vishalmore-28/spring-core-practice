package com.NIT.LabTask7.model;

import com.NIT.LabTask7.validation.BeanValidator;

public class Doctor {

    private Integer doctorId;
    private String doctorName;
    private String specialization;
    private Integer experience;

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = BeanValidator.requirePositiveInt(doctorId, "doctorId");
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

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = BeanValidator.requireNonNegativeInt(experience, "experience");
    }

    @Override
    public String toString() {
        return "Doctor [doctorId=" + doctorId + ", doctorName=" + doctorName
                + ", specialization=" + specialization + ", experience=" + experience + "]";
    }
}
