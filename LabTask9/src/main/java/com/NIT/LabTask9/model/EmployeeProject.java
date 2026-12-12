package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class EmployeeProject {

    private String projectId;
    private String projectName;
    private String employeeName;
    private String duration;

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = BeanValidator.requireNonBlank(projectId, "projectId");
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = BeanValidator.requireNonBlank(projectName, "projectName");
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = BeanValidator.requireNonBlank(employeeName, "employeeName");
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = BeanValidator.requireNonBlank(duration, "duration");
    }

    @Override
    public String toString() {
        return "EmployeeProject [projectId=" + projectId + ", projectName=" + projectName
                + ", employeeName=" + employeeName + ", duration=" + duration + "]";
    }
}
