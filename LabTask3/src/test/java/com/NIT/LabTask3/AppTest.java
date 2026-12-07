package com.NIT.LabTask3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask3.model.BankCustomer;
import com.NIT.LabTask3.model.Doctor;
import com.NIT.LabTask3.model.MovieBooking;
import com.NIT.LabTask3.model.Product;
import com.NIT.LabTask3.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for hybrid constructor + setter injection and validation in LabTask3.
 */
class AppTest {

    @Test
    void loadsAllHybridInjectedBeans() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            BankCustomer bank = ctx.getBean("BankCustomer", BankCustomer.class);
            assertNotNull(bank);
            assertEquals(212, bank.getCustomerId());
            assertEquals("Savings", bank.getAccountType());
            assertEquals("HDFC", bank.getBranchName());

            Doctor doctor = ctx.getBean("Doctor", Doctor.class);
            assertNotNull(doctor);
            assertEquals("Dr. Sharma", doctor.getDoctorName());
            assertEquals("Eye Specialist", doctor.getSpecialization());
            assertEquals("ABC Hospital", doctor.getHospitalName());

            Product product = ctx.getBean("Product", Product.class);
            assertNotNull(product);
            assertEquals("Electronics", product.getCategory());
            assertEquals(125000.0, product.getPrice());
            assertEquals("Samsung", product.getBrand());

            Student student = ctx.getBean("Student", Student.class);
            assertNotNull(student);
            assertEquals(1232, student.getStudentId());
            assertEquals("BAMU", student.getUniversityName());
            assertEquals("Hyderabad", student.getCity());

            MovieBooking booking = ctx.getBean("MovieBooking", MovieBooking.class);
            assertNotNull(booking);
            assertEquals("RRR", booking.getMovieName());
            assertEquals(23, booking.getSeatNumber());
            assertEquals("12:30AM", booking.getShowTime());
        }
    }

    @Test
    void rejectsInvalidConstructorAndSetterValues() {
        assertThrows(IllegalArgumentException.class, () -> new BankCustomer(0, "Vishal"));
        assertThrows(IllegalArgumentException.class, () -> new Doctor(101, "   "));
        assertThrows(IllegalArgumentException.class, () -> new Student(-5, "Vishal"));

        Product product = new Product(111, "Mobile");
        assertThrows(IllegalArgumentException.class, () -> product.setPrice(-1.0));
        assertThrows(IllegalArgumentException.class, () -> product.setPrice(null));
        assertThrows(IllegalArgumentException.class, () -> product.setBrand(""));

        MovieBooking booking = new MovieBooking(111, "RRR");
        assertThrows(IllegalArgumentException.class, () -> booking.setSeatNumber(0));
        assertThrows(IllegalArgumentException.class, () -> booking.setShowTime(null));
    }
}
