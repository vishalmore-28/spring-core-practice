package com.NIT.LabTask2;

import com.NIT.LabTask2.model.BankAccount;
import com.NIT.LabTask2.model.Book;
import com.NIT.LabTask2.model.Car;
import com.NIT.LabTask2.model.Employee;
import com.NIT.LabTask2.model.Mobile;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring XML constructor injection across all five
 * LabTask2 domain beans.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask2/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            Employee emp = ctx.getBean("Question1", Employee.class);
            Book book = ctx.getBean("Question2", Book.class);
            Car car = ctx.getBean("Question3", Car.class);
            BankAccount bank = ctx.getBean("Question4", BankAccount.class);
            Mobile mobile = ctx.getBean("Question5", Mobile.class);

            System.out.println("=== Spring Core LabTask2: XML Constructor Injection ===");
            System.out.println("Question 1 -> " + emp);
            System.out.println("Question 2 -> " + book);
            System.out.println("Question 3 -> " + car);
            System.out.println("Question 4 -> " + bank);
            System.out.println("Question 5 -> " + mobile);
        }
    }
}
