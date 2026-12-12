package com.NIT.LabTask14;

import com.NIT.LabTask14.controller.IrrigationController;
import com.NIT.LabTask14.controller.RoomAllocationService;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating @Primary default selection and @Qualifier overrides.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask14/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core LabTask14: @Primary vs @Qualifier ===");

            System.out.println("[IrrigationController]");
            ctx.getBean("irrigationController", IrrigationController.class)
                    .runAllSystems()
                    .forEach(System.out::println);

            System.out.println("[RoomAllocationService]");
            ctx.getBean("roomAllocationService", RoomAllocationService.class)
                    .allocateAllRoomTypes()
                    .forEach(System.out::println);
        }
    }
}
