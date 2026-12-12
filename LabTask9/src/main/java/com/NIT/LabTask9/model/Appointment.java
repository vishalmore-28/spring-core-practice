package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class Appointment {

    private String appointmentId;
    private String patientName;
    private String doctorName;
    private String appointmentTime;

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = BeanValidator.requireNonBlank(appointmentId, "appointmentId");
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = BeanValidator.requireNonBlank(patientName, "patientName");
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = BeanValidator.requireNonBlank(doctorName, "doctorName");
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = BeanValidator.requireNonBlank(appointmentTime, "appointmentTime");
    }

    @Override
    public String toString() {
        return "Appointment [appointmentId=" + appointmentId + ", patientName=" + patientName
                + ", doctorName=" + doctorName + ", appointmentTime=" + appointmentTime + "]";
    }
}
