package com.NIT.LabTask7.model;

import com.NIT.LabTask7.validation.BeanValidator;

public class Student {

    private Integer studentId;
    private String studentName;
    private String course;
    private Double marks;

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = BeanValidator.requirePositiveInt(studentId, "studentId");
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = BeanValidator.requireNonBlank(studentName, "studentName");
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = BeanValidator.requireNonBlank(course, "course");
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = BeanValidator.requireNonNegativeDouble(marks, "marks");
    }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", studentName=" + studentName
                + ", course=" + course + ", marks=" + marks + "]";
    }
}
