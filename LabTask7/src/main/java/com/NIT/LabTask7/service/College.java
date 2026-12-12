package com.NIT.LabTask7.service;

import com.NIT.LabTask7.model.Student;
import com.NIT.LabTask7.validation.BeanValidator;
import java.util.List;

public class College {

    private List<Student> students;

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = BeanValidator.requireNonEmptyCollection(students, "students");
    }

    public void displayStudents() {
        for (Student student : students) {
            System.out.println("Student ID: " + student.getStudentId()
                    + ", Name: " + student.getStudentName()
                    + ", Course: " + student.getCourse()
                    + ", Marks: " + student.getMarks());
        }
    }
}
