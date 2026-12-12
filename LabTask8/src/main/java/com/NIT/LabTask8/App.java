package com.NIT.LabTask8;

import com.NIT.LabTask8.model.FoodOrder;
import com.NIT.LabTask8.model.MovieTicket;
import com.NIT.LabTask8.model.ProductOrder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring prototype bean scope across FoodOrder,
 * MovieTicket, and ProductOrder.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask8/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core LabTask8: Prototype Bean Scope ===");

            FoodOrder order1 = ctx.getBean("foodOrder", FoodOrder.class);
            FoodOrder order2 = ctx.getBean("foodOrder", FoodOrder.class);
            order1.setOrderId(101);
            order1.setCustomerName("Vishal");
            order1.setFoodItem("Pizza");
            order1.setAmount(299.0);
            order2.setOrderId(102);
            order2.setCustomerName("Rahul");
            order2.setFoodItem("Burger");
            order2.setAmount(199.0);
            System.out.println("Q1 -> " + order1 + " | " + order2 + " | sameInstance=" + (order1 == order2));

            MovieTicket ticket1 = ctx.getBean("movieTicket", MovieTicket.class);
            MovieTicket ticket2 = ctx.getBean("movieTicket", MovieTicket.class);
            ticket1.setTicketId(11);
            ticket1.setMovieName("Kantara");
            ticket1.setCustomerName("Vishal");
            ticket1.setSeatNumber("A12");
            ticket2.setTicketId(12);
            ticket2.setMovieName("KGF");
            ticket2.setCustomerName("Rahul");
            ticket2.setSeatNumber("B08");
            System.out.println("Q2 -> " + ticket1 + " | " + ticket2 + " | sameInstance=" + (ticket1 == ticket2));

            ProductOrder po1 = ctx.getBean("productOrder", ProductOrder.class);
            ProductOrder po2 = ctx.getBean("productOrder", ProductOrder.class);
            po1.setOrderId(11);
            po1.setProductName("Mobile");
            po1.setCustomerName("Vishal");
            po1.setPrice(25000.0);
            po2.setOrderId(12);
            po2.setProductName("TV");
            po2.setCustomerName("Rahul");
            po2.setPrice(45000.0);
            System.out.println("Q3 -> " + po1 + " | " + po2 + " | sameInstance=" + (po1 == po2));
        }
    }
}
