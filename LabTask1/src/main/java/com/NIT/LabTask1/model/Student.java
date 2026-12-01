package com.NIT.LabTask1.model;

import com.NIT.LabTask1.validation.BeanValidator;

/**
 * Student domain bean configured via Spring XML setter injection.
 */
public class Student {

    private int rollNo;
    private String name;
    private String course;

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = BeanValidator.requirePositive(rollNo, "rollNo");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = BeanValidator.requireNonBlank(name, "name");
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = BeanValidator.requireNonBlank(course, "course");
    }

    @Override
    public String toString() {
        return "Student [rollNo=" + rollNo + ", name=" + name + ", course=" + course + "]";
    }
}
