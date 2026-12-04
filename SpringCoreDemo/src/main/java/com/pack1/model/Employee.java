package com.pack1.model;

import com.pack1.validation.BeanValidator;

/**
 * Employee domain bean wired via Spring XML setter injection.
 */
public class Employee {

    private int employeeId;
    private String employeeName;
    private double employeeSalary;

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

    public double getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(double employeeSalary) {
        this.employeeSalary = BeanValidator.requireNonNegative(employeeSalary, "employeeSalary");
    }

    /**
     * Prints formatted employee details to standard output.
     */
    public void display() {
        System.out.println("=== Spring Core Demo: Employee Details ===");
        System.out.println("Employee ID     : " + employeeId);
        System.out.println("Employee Name   : " + employeeName);
        System.out.println("Employee Salary : " + employeeSalary);
    }

    @Override
    public String toString() {
        return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", employeeSalary=" + employeeSalary + "]";
    }
}
