package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class Company {

    private String companyId;
    private String companyName;
    private String location;

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = BeanValidator.requireNonBlank(companyId, "companyId");
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = BeanValidator.requireNonBlank(companyName, "companyName");
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = BeanValidator.requireNonBlank(location, "location");
    }

    @Override
    public String toString() {
        return "Company [companyId=" + companyId + ", companyName=" + companyName
                + ", location=" + location + "]";
    }
}
