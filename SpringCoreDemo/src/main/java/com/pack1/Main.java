package com.pack1;

import com.pack1.model.Employee;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring IoC container initialization and XML bean
 * retrieval for SpringCoreDemo.
 */
public class Main {

    static final String CONFIG_LOCATION = "applicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext context = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            Employee emp = context.getBean("emp", Employee.class);
            emp.display();
            System.out.println("Bean toString() : " + emp);
        }
    }
}
