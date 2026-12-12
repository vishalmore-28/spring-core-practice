package com.NIT.LabTask14.service;

import org.springframework.stereotype.Component;

@Component("rainWaterIrrigation")
public class RainWaterIrrigation implements IrrigationSystem {

    @Override
    public String irrigate() {
        return "Irrigation System working on RainWater Irrigation";
    }
}
