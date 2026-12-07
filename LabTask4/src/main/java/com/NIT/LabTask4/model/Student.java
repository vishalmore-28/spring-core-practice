package com.NIT.LabTask4.model;

import com.NIT.LabTask4.validation.BeanValidator;

/**
 * Student bean autowired with Course via XML autowire="byName".
 */
public class Student {

    private int studentId;
    private String studentName;
    private Course course;

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = BeanValidator.requirePositive(studentId, "studentId");
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = BeanValidator.requireNonBlank(studentName, "studentName");
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = BeanValidator.requireNonNull(course, "course");
    }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", studentName=" + studentName + ", course=" + course + "]";
    }
}
