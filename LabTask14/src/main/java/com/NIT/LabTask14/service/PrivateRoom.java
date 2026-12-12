package com.NIT.LabTask14.service;

import org.springframework.stereotype.Component;

@Component("privateRoom")
public class PrivateRoom implements HospitalRoom {

    @Override
    public String allocateRoom() {
        return "Private Room Allocated";
    }
}
