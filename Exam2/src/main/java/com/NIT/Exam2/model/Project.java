package com.NIT.Exam2.model;

import com.NIT.Exam2.validation.BeanValidator;

public class Project {

    private int projectId;
    private String projectName;
    private String technology;

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = BeanValidator.requirePositiveInt(projectId, "projectId");
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = BeanValidator.requireNonBlank(projectName, "projectName");
    }

    public String getTechnology() {
        return technology;
    }

    public void setTechnology(String technology) {
        this.technology = BeanValidator.requireNonBlank(technology, "technology");
    }

    @Override
    public String toString() {
        return "Project [projectId=" + projectId + ", projectName=" + projectName
                + ", technology=" + technology + "]";
    }
}
