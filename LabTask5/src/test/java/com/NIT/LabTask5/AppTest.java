package com.NIT.LabTask5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask5.model.BankAccount;
import com.NIT.LabTask5.model.Doctor;
import com.NIT.LabTask5.model.FoodOrder;
import com.NIT.LabTask5.model.Hospital;
import com.NIT.LabTask5.model.Order;
import com.NIT.LabTask5.model.SchoolClass;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for Spring XML autowiring (byType & byName) and bean validation in LabTask5.
 */
class AppTest {

    @Test
    void autowiresAllFiveBeanPairsByTypeAndByName() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            Hospital hospital = ctx.getBean("Hospital", Hospital.class);
            assertNotNull(hospital.getDoctor());
            assertEquals("Dr. Sharma", hospital.getDoctor().getDoctorName());
            assertEquals("ENT", hospital.getDoctor().getSpecialization());

            Order order = ctx.getBean("Order", Order.class);
            assertNotNull(order.getPayment());
            assertEquals("UPI", order.getPayment().getPaymentMode());

            SchoolClass schoolClass = ctx.getBean("SchoolClass", SchoolClass.class);
            assertNotNull(schoolClass.getTeacher());
            assertEquals("Ravi Sir", schoolClass.getTeacher().getTeacherName());
            assertEquals("Core Java", schoolClass.getTeacher().getSubject());

            FoodOrder foodOrder = ctx.getBean("FoodOrder", FoodOrder.class);
            assertNotNull(foodOrder.getDeliveryPartner());
            assertEquals("Veg Biryani", foodOrder.getFoodName());
            assertEquals("Arun", foodOrder.getDeliveryPartner().getPartnerName());

            BankAccount bankAccount = ctx.getBean("BankAccount", BankAccount.class);
            assertNotNull(bankAccount.getCustomer());
            assertEquals("Savings", bankAccount.getAccountType());
            assertEquals("Arun", bankAccount.getCustomer().getCustomerName());
        }
    }

    @Test
    void rejectsBlankPropertiesAndNullCollaborators() {
        Doctor doctor = new Doctor();
        assertThrows(IllegalArgumentException.class, () -> doctor.setDoctorName(" "));
        assertThrows(IllegalArgumentException.class, () -> doctor.setSpecialization(null));

        Hospital hospital = new Hospital();
        assertThrows(IllegalArgumentException.class, () -> hospital.setHospitalName(""));
        assertThrows(NullPointerException.class, () -> hospital.setDoctor(null));

        Order order = new Order();
        assertThrows(NullPointerException.class, () -> order.setPayment(null));

        FoodOrder foodOrder = new FoodOrder();
        assertThrows(IllegalArgumentException.class, () -> foodOrder.setFoodName("  "));
        assertThrows(NullPointerException.class, () -> foodOrder.setDeliveryPartner(null));

        BankAccount bankAccount = new BankAccount();
        assertThrows(NullPointerException.class, () -> bankAccount.setCustomer(null));
    }
}
