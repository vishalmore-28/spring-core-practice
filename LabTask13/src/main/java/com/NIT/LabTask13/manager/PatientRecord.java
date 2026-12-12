package com.NIT.LabTask13.manager;

import com.NIT.LabTask13.service.Doctor;
import com.NIT.LabTask13.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class PatientRecord {

    private String patientName = "Vishal";
    private Doctor doctor;

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = BeanValidator.requireNonBlank(patientName, "patientName");
    }

    @Autowired
    @Qualifier("cardiologist")
    public void setDoctor(Doctor doctor) {
        this.doctor = BeanValidator.requireNonNull(doctor, "doctor");
    }

    public String displayPatientDetails() {
        return "Patient: " + patientName + " | Assigned Doctor: Cardiologist | "
                + BeanValidator.requireNonNull(doctor, "doctor").consultation();
    }
}
