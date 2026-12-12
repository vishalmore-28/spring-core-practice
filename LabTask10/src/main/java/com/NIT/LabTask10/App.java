package com.NIT.LabTask10;

import com.NIT.LabTask10.model.BankAccount;
import com.NIT.LabTask10.model.Course;
import com.NIT.LabTask10.model.Doctor;
import com.NIT.LabTask10.model.Employee;
import com.NIT.LabTask10.model.MobilePhone;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating external .properties value injection via
 * @PropertySource, PropertySourcesPlaceholderConfigurer, and @Value.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask10/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core LabTask10: @PropertySource & @Value Injection ===");
            System.out.println("Question 1 -> " + ctx.getBean("employee", Employee.class));
            System.out.println("Question 2 -> " + ctx.getBean("mobile", MobilePhone.class));
            System.out.println("Question 3 -> " + ctx.getBean("bankAccount", BankAccount.class));
            System.out.println("Question 4 -> " + ctx.getBean("course", Course.class));
            System.out.println("Question 5 -> " + ctx.getBean("doctor", Doctor.class));
        }
    }
}
