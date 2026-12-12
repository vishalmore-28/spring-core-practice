package com.NIT.LabTask7.model;

import com.NIT.LabTask7.validation.BeanValidator;

public class Employee {

    private Integer employeeId;
    private String employeeName;
    private String department;
    private Double salary;

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = BeanValidator.requirePositiveInt(employeeId, "employeeId");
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

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = BeanValidator.requireNonNegativeDouble(salary, "salary");
    }

    @Override
    public String toString() {
        return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName
                + ", department=" + department + ", salary=" + salary + "]";
    }
}
