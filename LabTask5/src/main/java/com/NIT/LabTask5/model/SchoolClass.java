package com.NIT.LabTask5.model;

import com.NIT.LabTask5.validation.BeanValidator;

/**
 * SchoolClass bean receiving a Teacher collaborator via Spring XML byType autowiring.
 */
public class SchoolClass {

    private String className;
    private String section;
    private Teacher teacher;

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = BeanValidator.requireNonBlank(className, "className");
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = BeanValidator.requireNonBlank(section, "section");
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = BeanValidator.requireNonNull(teacher, "teacher");
    }

    @Override
    public String toString() {
        return "SchoolClass [className=" + className + ", section=" + section + ", teacher=" + teacher + "]";
    }
}
