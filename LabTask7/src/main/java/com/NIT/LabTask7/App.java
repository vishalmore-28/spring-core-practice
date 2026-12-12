package com.NIT.LabTask7;

import com.NIT.LabTask7.service.College;
import com.NIT.LabTask7.service.Company;
import com.NIT.LabTask7.service.Hospital;
import com.NIT.LabTask7.service.ShoppingCart;
import com.NIT.LabTask7.service.TrainingInstitute;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring XML object-collection injection using
 * bean references inside list, set, map, and Vector properties.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask7/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core LabTask7: Object Collection Injection ===");

            System.out.println("[Question 1 - College]");
            ctx.getBean("college", College.class).displayStudents();

            System.out.println("[Question 2 - Company]");
            ctx.getBean("company", Company.class).displayEmployees();

            System.out.println("[Question 3 - ShoppingCart]");
            ctx.getBean("shoppingCart", ShoppingCart.class).displayProducts();

            System.out.println("[Question 4 - Hospital]");
            ctx.getBean("hospital", Hospital.class).displayDoctors();

            System.out.println("[Question 5 - TrainingInstitute]");
            ctx.getBean("trainingInstitute", TrainingInstitute.class).displayCourses();
        }
    }
}
