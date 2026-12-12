package com.NIT.LabTask13.service;

import org.springframework.stereotype.Component;

@Component("pythonMentor")
public class PythonMentor implements Mentor {

    @Override
    public String guidance() {
        return "Python Mentor: Practice Python programming and build projects.";
    }
}
