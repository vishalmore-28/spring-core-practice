package com.NIT.LabTask14.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component("dripIrrigation")
public class DripIrrigation implements IrrigationSystem {

    @Override
    public String irrigate() {
        return "Irrigation System working on Drip Irrigation";
    }
}
