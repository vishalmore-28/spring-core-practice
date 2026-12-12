package com.NIT.LabTask14;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.NIT.LabTask14.controller.IrrigationController;
import com.NIT.LabTask14.controller.RoomAllocationService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests verifying @Primary default wiring and @Qualifier overrides.
 */
class AppTest {

    @Test
    void resolvesPrimaryBeanByDefaultAndSpecificBeansViaQualifier() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            IrrigationController irrigation = ctx.getBean("irrigationController", IrrigationController.class);
            List<String> irrigationOutputs = irrigation.runAllSystems();
            assertEquals(3, irrigationOutputs.size());
            assertTrue(irrigationOutputs.get(0).contains("Drip Irrigation"));
            assertTrue(irrigationOutputs.get(1).contains("Sprinkler Irrigation"));
            assertTrue(irrigationOutputs.get(2).contains("RainWater Irrigation"));

            RoomAllocationService rooms = ctx.getBean("roomAllocationService", RoomAllocationService.class);
            List<String> roomOutputs = rooms.allocateAllRoomTypes();
            assertEquals(3, roomOutputs.size());
            assertTrue(roomOutputs.get(0).contains("General Ward Allocated"));
            assertTrue(roomOutputs.get(1).contains("ICU Room Allocated"));
            assertTrue(roomOutputs.get(2).contains("Private Room Allocated"));
        }
    }
}
