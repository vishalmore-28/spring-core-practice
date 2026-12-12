package com.NIT.LabTask13.service;

import org.springframework.stereotype.Service;

@Service("cardiologist")
public class Cardiologist implements Doctor {

    @Override
    public String consultation() {
        return "Cardiologist handling the patient";
    }
}
