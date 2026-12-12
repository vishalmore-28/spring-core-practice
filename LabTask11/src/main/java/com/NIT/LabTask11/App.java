package com.NIT.LabTask11;

import com.NIT.LabTask11.model.Account;
import com.NIT.LabTask11.model.Employee;
import com.NIT.LabTask11.model.Product;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring XML <context:property-placeholder> with @Value.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask11/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core LabTask11: XML Property Placeholder & @Value ===");
            System.out.println("Question 1 -> " + ctx.getBean("employee", Employee.class));
            System.out.println("Question 2 -> " + ctx.getBean("product", Product.class));
            System.out.println("Question 3 -> " + ctx.getBean("account", Account.class));
        }
    }
}
