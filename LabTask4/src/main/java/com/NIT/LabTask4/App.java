package com.NIT.LabTask4;

import com.NIT.LabTask4.model.Employee;
import com.NIT.LabTask4.model.Hospital;
import com.NIT.LabTask4.model.Laptop;
import com.NIT.LabTask4.model.Order;
import com.NIT.LabTask4.model.Student;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring XML autowiring (byName and byType) across
 * all five LabTask4 bean pairs.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask4/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            Employee emp = ctx.getBean("Employee", Employee.class);
            Order order = ctx.getBean("order", Order.class);
            Student student = ctx.getBean("Student", Student.class);
            Hospital hospital = ctx.getBean("hospital", Hospital.class);
            Laptop laptop = ctx.getBean("Laptop", Laptop.class);

            System.out.println("=== Spring Core LabTask4: XML Autowiring (byName & byType) ===");
            System.out.println("Question 1 -> " + emp);
            System.out.println("Question 2 -> " + order);
            System.out.println("Question 3 -> " + student);
            System.out.println("Question 4 -> " + hospital);
            System.out.println("Question 5 -> " + laptop);
        }
    }
}
