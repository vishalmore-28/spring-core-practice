package com.NIT.LabTask5.model;

import com.NIT.LabTask5.validation.BeanValidator;

/**
 * Teacher dependency bean autowired by type into SchoolClass.
 */
public class Teacher {

    private String teacherName;
    private String subject;

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = BeanValidator.requireNonBlank(teacherName, "teacherName");
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = BeanValidator.requireNonBlank(subject, "subject");
    }

    @Override
    public String toString() {
        return "Teacher [teacherName=" + teacherName + ", subject=" + subject + "]";
    }
}
