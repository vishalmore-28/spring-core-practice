package com.NIT.LabTask7.service;

import com.NIT.LabTask7.model.Course;
import com.NIT.LabTask7.validation.BeanValidator;
import java.util.Vector;

public class TrainingInstitute {

    private Vector<Course> courses;

    public Vector<Course> getCourses() {
        return courses;
    }

    public void setCourses(Vector<Course> courses) {
        this.courses = BeanValidator.requireNonEmptyCollection(courses, "courses");
    }

    public void displayCourses() {
        for (Course course : courses) {
            System.out.println("Course ID: " + course.getCourseId()
                    + ", Name: " + course.getCourseName()
                    + ", Duration: " + course.getDuration() + " months"
                    + ", Fees: " + course.getFees());
        }
    }
}
