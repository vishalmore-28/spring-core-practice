package com.NIT.LabTask1;

import com.NIT.LabTask1.model.Bank;
import com.NIT.LabTask1.model.Employee;
import com.NIT.LabTask1.model.Mobile;
import com.NIT.LabTask1.model.Product;
import com.NIT.LabTask1.model.Student;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring IoC container initialization and XML setter
 * injection across all five LabTask1 domain beans.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask1/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            Employee emp = ctx.getBean("task1", Employee.class);
            Student stu = ctx.getBean("task2", Student.class);
            Product pro = ctx.getBean("task3", Product.class);
            Bank bank = ctx.getBean("task4", Bank.class);
            Mobile mobile = ctx.getBean("task5", Mobile.class);

            System.out.println("=== Spring Core LabTask1: XML Setter Injection ===");
            System.out.println("Task 1 -> " + emp);
            System.out.println("Task 2 -> " + stu);
            System.out.println("Task 3 -> " + pro);
            System.out.println("Task 4 -> " + bank);
            System.out.println("Task 5 -> " + mobile);
        }
    }
}
