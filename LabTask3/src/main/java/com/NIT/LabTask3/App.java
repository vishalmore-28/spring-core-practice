package com.NIT.LabTask3;

import com.NIT.LabTask3.model.BankCustomer;
import com.NIT.LabTask3.model.Doctor;
import com.NIT.LabTask3.model.MovieBooking;
import com.NIT.LabTask3.model.Product;
import com.NIT.LabTask3.model.Student;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating hybrid constructor + setter dependency injection
 * across all five LabTask3 domain beans.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask3/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            BankCustomer bank = ctx.getBean("BankCustomer", BankCustomer.class);
            Doctor doctor = ctx.getBean("Doctor", Doctor.class);
            Product product = ctx.getBean("Product", Product.class);
            Student student = ctx.getBean("Student", Student.class);
            MovieBooking booking = ctx.getBean("MovieBooking", MovieBooking.class);

            System.out.println("=== Spring Core LabTask3: Hybrid Constructor + Setter Injection ===");
            System.out.println("Question 1 -> " + bank);
            System.out.println("Question 2 -> " + doctor);
            System.out.println("Question 3 -> " + product);
            System.out.println("Question 4 -> " + student);
            System.out.println("Question 5 -> " + booking);
        }
    }
}
