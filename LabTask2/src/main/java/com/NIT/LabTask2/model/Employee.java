package com.NIT.LabTask2.model;

import com.NIT.LabTask2.validation.BeanValidator;

/**
 * Immutable Employee bean populated via Spring XML constructor injection.
 */
public class Employee {

    private final int employeeId;
    private final String employeeName;
    private final Double salary;

    public Employee(int employeeId, String employeeName, Double salary) {
        this.employeeId = BeanValidator.requirePositive(employeeId, "employeeId");
        this.employeeName = BeanValidator.requireNonBlank(employeeName, "employeeName");
        this.salary = BeanValidator.requireNonNegative(salary, "salary");
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public Double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", salary=" + salary + "]";
    }
}
