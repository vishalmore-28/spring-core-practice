package com.NIT.Exam2.model;

import com.NIT.Exam2.validation.BeanValidator;
import java.util.List;

public class Employee {

    private int empId;
    private String empName;
    private String designation;
    private Manager manager;
    private List<Project> projects;

    public Employee(int empId, String empName, String designation, Manager manager) {
        this.empId = BeanValidator.requirePositiveInt(empId, "empId");
        this.empName = BeanValidator.requireNonBlank(empName, "empName");
        this.designation = BeanValidator.requireNonBlank(designation, "designation");
        this.manager = BeanValidator.requireNonNull(manager, "manager");
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public String getDesignation() {
        return designation;
    }

    public Manager getManager() {
        return manager;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = BeanValidator.requireNonEmptyCollection(projects, "projects");
    }

    @Override
    public String toString() {
        return "Employee [empId=" + empId + ", empName=" + empName + ", designation=" + designation
                + ", manager=" + manager + ", projects=" + projects + "]";
    }
}
