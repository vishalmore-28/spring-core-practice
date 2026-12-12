package com.NIT.LabTask14.service;

import org.springframework.stereotype.Component;

@Component("icuRoom")
public class IcuRoom implements HospitalRoom {

    @Override
    public String allocateRoom() {
        return "ICU Room Allocated";
    }
}
