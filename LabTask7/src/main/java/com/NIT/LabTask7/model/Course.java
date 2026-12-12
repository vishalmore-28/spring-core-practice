package com.NIT.LabTask7.model;

import com.NIT.LabTask7.validation.BeanValidator;

public class Course {

    private Integer courseId;
    private String courseName;
    private Integer duration;
    private Double fees;

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = BeanValidator.requirePositiveInt(courseId, "courseId");
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = BeanValidator.requireNonBlank(courseName, "courseName");
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = BeanValidator.requirePositiveInt(duration, "duration");
    }

    public Double getFees() {
        return fees;
    }

    public void setFees(Double fees) {
        this.fees = BeanValidator.requireNonNegativeDouble(fees, "fees");
    }

    @Override
    public String toString() {
        return "Course [courseId=" + courseId + ", courseName=" + courseName
                + ", duration=" + duration + " months, fees=" + fees + "]";
    }
}
