package com.NIT.LabTask4.model;

import com.NIT.LabTask4.validation.BeanValidator;

/**
 * Department dependency bean autowired by name into Employee.
 */
public class Department {

    private String departmentId;
    private String departmentName;

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = BeanValidator.requireNonBlank(departmentId, "departmentId");
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = BeanValidator.requireNonBlank(departmentName, "departmentName");
    }

    @Override
    public String toString() {
        return "Department [departmentId=" + departmentId + ", departmentName=" + departmentName + "]";
    }
}
