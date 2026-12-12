package com.NIT.LabTask13;

import com.NIT.LabTask13.manager.FoodOrder;
import com.NIT.LabTask13.manager.OnlineCourse;
import com.NIT.LabTask13.manager.PatientRecord;
import com.NIT.LabTask13.manager.RailwayReservation;
import com.NIT.LabTask13.manager.SmartHomeController;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring component scanning (@Service / @Component)
 * combined with @Autowired and @Qualifier across five domain workflows.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask13/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core LabTask13: Component Scan + @Service/@Component + @Qualifier ===");
            System.out.println("Task 1 -> " + ctx.getBean("foodOrder", FoodOrder.class).makePayment());
            System.out.println("Task 2 -> " + ctx.getBean("patientRecord", PatientRecord.class).displayPatientDetails());
            System.out.println("Task 3 -> " + ctx.getBean("onlineCourse", OnlineCourse.class).displayCourseDetails());
            System.out.println("Task 4 -> " + ctx.getBean("smartHomeController", SmartHomeController.class).switchOnLight());
            System.out.println("Task 5 -> " + ctx.getBean("railwayReservation", RailwayReservation.class).bookTicket());
        }
    }
}
