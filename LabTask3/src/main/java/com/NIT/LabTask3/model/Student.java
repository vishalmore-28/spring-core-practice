package com.NIT.LabTask3.model;

import com.NIT.LabTask3.validation.BeanValidator;

/**
 * Student bean combining required constructor injection with optional setter injection.
 */
public class Student {

    private final int studentId;
    private final String studentName;
    private String course;
    private String universityName;
    private String city;

    public Student(int studentId, String studentName) {
        this.studentId = BeanValidator.requirePositive(studentId, "studentId");
        this.studentName = BeanValidator.requireNonBlank(studentName, "studentName");
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = BeanValidator.requireNonBlank(course, "course");
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = BeanValidator.requireNonBlank(universityName, "universityName");
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = BeanValidator.requireNonBlank(city, "city");
    }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", studentName=" + studentName
                + ", course=" + course + ", universityName=" + universityName + ", city=" + city + "]";
    }
}
