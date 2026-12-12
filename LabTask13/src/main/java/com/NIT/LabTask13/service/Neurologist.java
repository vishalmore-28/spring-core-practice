package com.NIT.LabTask13.service;

import org.springframework.stereotype.Service;

@Service("neurologist")
public class Neurologist implements Doctor {

    @Override
    public String consultation() {
        return "Neurologist handling the patient";
    }
}
