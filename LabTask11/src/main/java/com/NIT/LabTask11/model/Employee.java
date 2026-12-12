package com.NIT.LabTask11.model;

import com.NIT.LabTask11.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Value;

public class Employee {

    private int id;
    private String name;
    private String department;
    private String city;

    public int getId() {
        return id;
    }

    @Value("${emp.id}")
    public void setId(int id) {
        this.id = BeanValidator.requirePositiveInt(id, "id");
    }

    public String getName() {
        return name;
    }

    @Value("${emp.name}")
    public void setName(String name) {
        this.name = BeanValidator.requireNonBlank(name, "name");
    }

    public String getDepartment() {
        return department;
    }

    @Value("${emp.department}")
    public void setDepartment(String department) {
        this.department = BeanValidator.requireNonBlank(department, "department");
    }

    public String getCity() {
        return city;
    }

    @Value("${emp.city}")
    public void setCity(String city) {
        this.city = BeanValidator.requireNonBlank(city, "city");
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", city=" + city + "]";
    }
}
