package com.NIT.Exam3;

import com.NIT.Exam3.processor.OrderProcessor;
import com.NIT.Exam3.runner.CommandLineRunner;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating component-scanned OrderProcessor (@Qualifier)
 * and FoodDeliveryRunner with externalized Application.properties.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/Exam3/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core Exam3: Component Scan, @Qualifier & Runner ===");
            OrderProcessor processor = ctx.getBean("orderProcessor", OrderProcessor.class);
            System.out.println("Direct Order -> " + processor.processOrder("ORD-100", 123.0));

            CommandLineRunner runner = ctx.getBean("foodDeliveryRunner", CommandLineRunner.class);
            runner.run("ORD-101");
        }
    }
}
