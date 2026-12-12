package com.NIT.Exam1.model;

import com.NIT.Exam1.validation.BeanValidator;

public class Employee {

    private String employeeId;
    private String employeeName;
    private String department;

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = BeanValidator.requireNonBlank(employeeId, "employeeId");
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = BeanValidator.requireNonBlank(employeeName, "employeeName");
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = BeanValidator.requireNonBlank(department, "department");
    }

    @Override
    public String toString() {
        return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName
                + ", department=" + department + "]";
    }
}
