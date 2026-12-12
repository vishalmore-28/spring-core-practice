package com.NIT.Exam1;

import com.NIT.Exam1.model.Car;
import com.NIT.Exam1.model.Employee;
import com.NIT.Exam1.model.Mobile;
import com.NIT.Exam1.model.Product;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point exercising constructor injection, setter injection,
 * autowire="byType", and autowire="byName".
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/Exam1/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core Exam1: Constructor, Setter & XML Autowiring ===");
            System.out.println("Product (constructor) -> " + ctx.getBean("product", Product.class));
            System.out.println("Employee (setter) -> " + ctx.getBean("employee", Employee.class));
            System.out.println("Car (byType) -> " + ctx.getBean("car", Car.class));
            System.out.println("Mobile (byName) -> " + ctx.getBean("mobile", Mobile.class));
        }
    }
}
