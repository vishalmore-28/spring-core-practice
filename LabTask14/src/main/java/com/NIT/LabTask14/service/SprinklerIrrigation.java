package com.NIT.LabTask14.service;

import org.springframework.stereotype.Component;

@Component("sprinklerIrrigation")
public class SprinklerIrrigation implements IrrigationSystem {

    @Override
    public String irrigate() {
        return "Irrigation System working on Sprinkler Irrigation";
    }
}
