package com.NIT.LabTask14.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component("generalWard")
public class GeneralWard implements HospitalRoom {

    @Override
    public String allocateRoom() {
        return "General Ward Allocated";
    }
}
