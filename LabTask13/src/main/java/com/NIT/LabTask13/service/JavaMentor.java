package com.NIT.LabTask13.service;

import org.springframework.stereotype.Component;

@Component("javaMentor")
public class JavaMentor implements Mentor {

    @Override
    public String guidance() {
        return "Java Mentor: Practice Core Java and solve coding problems regularly.";
    }
}
