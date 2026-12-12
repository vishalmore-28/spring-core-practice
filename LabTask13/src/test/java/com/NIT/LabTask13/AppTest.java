package com.NIT.LabTask13;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.NIT.LabTask13.manager.FoodOrder;
import com.NIT.LabTask13.manager.OnlineCourse;
import com.NIT.LabTask13.manager.PatientRecord;
import com.NIT.LabTask13.manager.RailwayReservation;
import com.NIT.LabTask13.manager.SmartHomeController;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for component-scanned @Service/@Component beans and @Qualifier wiring.
 */
class AppTest {

    @Test
    void wiresAllFiveComponentScannedStrategiesCleanly() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            assertTrue(ctx.getBean("foodOrder", FoodOrder.class).makePayment().contains("Processing Payment Using UPI"));
            assertTrue(ctx.getBean("patientRecord", PatientRecord.class).displayPatientDetails()
                    .contains("Cardiologist handling the patient"));
            assertEquals("Course: Java Full Stack | Selected Mentor: Java Mentor | Java Mentor: Practice Core Java and solve coding problems regularly.",
                    ctx.getBean("onlineCourse", OnlineCourse.class).displayCourseDetails());
            assertTrue(ctx.getBean("smartHomeController", SmartHomeController.class).switchOnLight()
                    .contains("Google Assistant"));
            assertTrue(ctx.getBean("railwayReservation", RailwayReservation.class).bookTicket()
                    .contains("Online Booking"));
        }
    }

    @Test
    void rejectsNullCollaboratorsAndInvalidFields() {
        FoodOrder order = new FoodOrder();
        assertThrows(NullPointerException.class, () -> order.setPaymentService(null));

        PatientRecord record = new PatientRecord();
        assertThrows(IllegalArgumentException.class, () -> record.setPatientName(" "));

        RailwayReservation reservation = new RailwayReservation();
        assertThrows(IllegalArgumentException.class, () -> reservation.setTrainNumber(0));
    }
}
