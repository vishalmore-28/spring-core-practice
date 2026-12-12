package com.NIT.Exam2.model;

import com.NIT.Exam2.validation.BeanValidator;

public class Manager {

    private int managerId;
    private String managerName;

    public int getManagerId() {
        return managerId;
    }

    public void setManagerId(int managerId) {
        this.managerId = BeanValidator.requirePositiveInt(managerId, "managerId");
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = BeanValidator.requireNonBlank(managerName, "managerName");
    }

    @Override
    public String toString() {
        return "Manager [managerId=" + managerId + ", managerName=" + managerName + "]";
    }
}
