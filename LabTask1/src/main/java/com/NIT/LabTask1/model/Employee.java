package com.NIT.LabTask1.model;

import com.NIT.LabTask1.validation.BeanValidator;

/**
 * Employee domain bean configured via Spring XML setter injection.
 */
public class Employee {

    private int employeeId;
    private String employeeName;
    private String department;

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = BeanValidator.requirePositive(employeeId, "employeeId");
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
        return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", department=" + department + "]";
    }
}
