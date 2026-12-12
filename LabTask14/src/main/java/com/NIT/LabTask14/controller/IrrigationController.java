package com.NIT.LabTask14.controller;

import com.NIT.LabTask14.service.IrrigationSystem;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

/**
 * Demonstrates @Primary default injection alongside @Qualifier overrides.
 */
@Controller("irrigationController")
public class IrrigationController {

    private final IrrigationSystem defaultIrrigation;
    private final IrrigationSystem sprinklerIrrigation;
    private final IrrigationSystem rainWaterIrrigation;

    @Autowired
    public IrrigationController(
            IrrigationSystem defaultIrrigation,
            @Qualifier("sprinklerIrrigation") IrrigationSystem sprinklerIrrigation,
            @Qualifier("rainWaterIrrigation") IrrigationSystem rainWaterIrrigation) {
        this.defaultIrrigation = defaultIrrigation;
        this.sprinklerIrrigation = sprinklerIrrigation;
        this.rainWaterIrrigation = rainWaterIrrigation;
    }

    public List<String> runAllSystems() {
        return List.of(
                "Primary (@Primary) -> " + defaultIrrigation.irrigate(),
                "Sprinkler (@Qualifier) -> " + sprinklerIrrigation.irrigate(),
                "RainWater (@Qualifier) -> " + rainWaterIrrigation.irrigate()
        );
    }
}
