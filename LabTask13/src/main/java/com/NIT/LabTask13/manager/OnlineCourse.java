package com.NIT.LabTask13.manager;

import com.NIT.LabTask13.service.Mentor;
import com.NIT.LabTask13.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class OnlineCourse {

    private String courseName = "Java Full Stack";
    private Mentor mentor;

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = BeanValidator.requireNonBlank(courseName, "courseName");
    }

    @Autowired
    @Qualifier("javaMentor")
    public void setMentor(Mentor mentor) {
        this.mentor = BeanValidator.requireNonNull(mentor, "mentor");
    }

    public String displayCourseDetails() {
        return "Course: " + courseName + " | Selected Mentor: Java Mentor | "
                + BeanValidator.requireNonNull(mentor, "mentor").guidance();
    }
}
