package com.NIT.LabTask10.model;

import com.NIT.LabTask10.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Value;

public class Doctor {

    private int doctorId;
    private String doctorName;
    private String specialization;
    private String hospitalName;
    private double consultationFee;

    public int getDoctorId() {
        return doctorId;
    }

    @Value("${doctor.doctorId}")
    public void setDoctorId(int doctorId) {
        this.doctorId = BeanValidator.requirePositiveInt(doctorId, "doctorId");
    }

    public String getDoctorName() {
        return doctorName;
    }

    @Value("${doctor.doctorName}")
    public void setDoctorName(String doctorName) {
        this.doctorName = BeanValidator.requireNonBlank(doctorName, "doctorName");
    }

    public String getSpecialization() {
        return specialization;
    }

    @Value("${doctor.specialization}")
    public void setSpecialization(String specialization) {
        this.specialization = BeanValidator.requireNonBlank(specialization, "specialization");
    }

    public String getHospitalName() {
        return hospitalName;
    }

    @Value("${doctor.hospitalName}")
    public void setHospitalName(String hospitalName) {
        this.hospitalName = BeanValidator.requireNonBlank(hospitalName, "hospitalName");
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Value("${doctor.consultationFee}")
    public void setConsultationFee(double consultationFee) {
        this.consultationFee = BeanValidator.requireNonNegativeDouble(consultationFee, "consultationFee");
    }

    @Override
    public String toString() {
        return "Doctor [doctorId=" + doctorId + ", doctorName=" + doctorName
                + ", specialization=" + specialization + ", hospitalName=" + hospitalName
                + ", consultationFee=" + consultationFee + "]";
    }
}
