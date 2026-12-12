package com.NIT.LabTask10.model;

import com.NIT.LabTask10.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Value;

public class Employee {

    private int employeeId;
    private String employeeName;
    private String department;
    private double salary;

    public int getEmployeeId() {
        return employeeId;
    }

    @Value("${emp.id}")
    public void setEmployeeId(int employeeId) {
        this.employeeId = BeanValidator.requirePositiveInt(employeeId, "employeeId");
    }

    public String getEmployeeName() {
        return employeeName;
    }

    @Value("${emp.name}")
    public void setEmployeeName(String employeeName) {
        this.employeeName = BeanValidator.requireNonBlank(employeeName, "employeeName");
    }

    public String getDepartment() {
        return department;
    }

    @Value("${emp.department}")
    public void setDepartment(String department) {
        this.department = BeanValidator.requireNonBlank(department, "department");
    }

    public double getSalary() {
        return salary;
    }

    @Value("${emp.salary}")
    public void setSalary(double salary) {
        this.salary = BeanValidator.requireNonNegativeDouble(salary, "salary");
    }

    @Override
    public String toString() {
        return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName
                + ", department=" + department + ", salary=" + salary + "]";
    }
}
