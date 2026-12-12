package com.NIT.LabTask10.model;

import com.NIT.LabTask10.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Value;

public class Course {

    private int courseId;
    private String courseName;
    private String instructor;
    private String duration;
    private double fees;

    public int getCourseId() {
        return courseId;
    }

    @Value("${course.courseId}")
    public void setCourseId(int courseId) {
        this.courseId = BeanValidator.requirePositiveInt(courseId, "courseId");
    }

    public String getCourseName() {
        return courseName;
    }

    @Value("${course.courseName}")
    public void setCourseName(String courseName) {
        this.courseName = BeanValidator.requireNonBlank(courseName, "courseName");
    }

    public String getInstructor() {
        return instructor;
    }

    @Value("${course.instructor}")
    public void setInstructor(String instructor) {
        this.instructor = BeanValidator.requireNonBlank(instructor, "instructor");
    }

    public String getDuration() {
        return duration;
    }

    @Value("${course.duration}")
    public void setDuration(String duration) {
        this.duration = BeanValidator.requireNonBlank(duration, "duration");
    }

    public double getFees() {
        return fees;
    }

    @Value("${course.fees}")
    public void setFees(double fees) {
        this.fees = BeanValidator.requireNonNegativeDouble(fees, "fees");
    }

    @Override
    public String toString() {
        return "Course [courseId=" + courseId + ", courseName=" + courseName
                + ", instructor=" + instructor + ", duration=" + duration + ", fees=" + fees + "]";
    }
}
