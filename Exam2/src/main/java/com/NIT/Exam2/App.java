package com.NIT.Exam2;

import com.NIT.Exam2.model.Cab;
import com.NIT.Exam2.model.Course;
import com.NIT.Exam2.model.Employee;
import com.NIT.Exam2.model.Order;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating hybrid constructor+list injection, set injection,
 * and prototype-scoped Order & Cab beans.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/Exam2/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core Exam2: Hybrid DI, Collections & Prototype Scope ===");
            System.out.println("Employee -> " + ctx.getBean("employee", Employee.class));
            System.out.println("Course -> " + ctx.getBean("course", Course.class));

            Order o1 = ctx.getBean("order", Order.class);
            Order o2 = ctx.getBean("order", Order.class);
            o1.setOrderId("ORD-101");
            o1.setCustomerName("Vishal");
            o1.setProductName("Laptop");
            o1.setAmount(65000.0);
            o2.setOrderId("ORD-102");
            o2.setCustomerName("Rahul");
            o2.setProductName("Monitor");
            o2.setAmount(18000.0);
            System.out.println("Orders (prototype sameRef=" + (o1 == o2) + ") -> " + o1 + " | " + o2);

            Cab c1 = ctx.getBean("cab", Cab.class);
            Cab c2 = ctx.getBean("cab", Cab.class);
            c1.setCabId("CAB-01");
            c1.setDriverName("Ramesh");
            c1.setCabType("Sedan");
            c1.setRatePerKm("15");
            c2.setCabId("CAB-02");
            c2.setDriverName("Suresh");
            c2.setCabType("SUV");
            c2.setRatePerKm("22");
            System.out.println("Cabs (prototype sameRef=" + (c1 == c2) + ") -> " + c1 + " | " + c2);
        }
    }
}
