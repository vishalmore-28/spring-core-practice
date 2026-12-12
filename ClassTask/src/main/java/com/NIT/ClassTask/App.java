package com.NIT.ClassTask;

import com.NIT.ClassTask.config.ShoppingConfiguration;
import com.NIT.ClassTask.service.Card;
import com.NIT.ClassTask.service.Paytm;
import com.NIT.ClassTask.service.PhonePay;
import com.NIT.ClassTask.service.ShoppingPayment;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Entry point demonstrating pure Java @Configuration, @PropertySources,
 * Environment lookups, and verified IPayment checkout strategies.
 */
public class App {

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx =
                     new AnnotationConfigApplicationContext(ShoppingConfiguration.class)) {
            System.out.println("=== Spring Core ClassTask: @Configuration + @PropertySources + Environment ===");
            System.out.println("Default Checkout -> " + ctx.getBean(ShoppingPayment.class).checkout(1499.0));
            System.out.println("Paytm -> " + ctx.getBean("paytm", Paytm.class).processPayment(599.0));
            System.out.println("PhonePe -> " + ctx.getBean("phonePay", PhonePay.class).processPayment(799.0));
            System.out.println("ICICI Card -> " + ctx.getBean("iciciCard", Card.class).processPayment(2499.0));
            System.out.println("SBI Card -> " + ctx.getBean("sbiCard", Card.class).processPayment(3299.0));
        }
    }
}
