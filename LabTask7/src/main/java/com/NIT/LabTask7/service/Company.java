package com.NIT.LabTask7.service;

import com.NIT.LabTask7.model.Employee;
import com.NIT.LabTask7.validation.BeanValidator;
import java.util.Set;

public class Company {

    private Set<Employee> employees;

    public Set<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(Set<Employee> employees) {
        this.employees = BeanValidator.requireNonEmptyCollection(employees, "employees");
    }

    public void displayEmployees() {
        for (Employee emp : employees) {
            System.out.println("Employee ID: " + emp.getEmployeeId()
                    + ", Name: " + emp.getEmployeeName()
                    + ", Dept: " + emp.getDepartment()
                    + ", Salary: " + emp.getSalary());
        }
    }
}
