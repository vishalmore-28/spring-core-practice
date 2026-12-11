package com.NIT.LabTask5;

import com.NIT.LabTask5.model.BankAccount;
import com.NIT.LabTask5.model.FoodOrder;
import com.NIT.LabTask5.model.Hospital;
import com.NIT.LabTask5.model.Order;
import com.NIT.LabTask5.model.SchoolClass;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating Spring XML autowiring (byType and byName) across
 * all five LabTask5 bean pairs.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask5/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            Hospital hospital = ctx.getBean("Hospital", Hospital.class);
            Order order = ctx.getBean("Order", Order.class);
            SchoolClass schoolClass = ctx.getBean("SchoolClass", SchoolClass.class);
            FoodOrder foodOrder = ctx.getBean("FoodOrder", FoodOrder.class);
            BankAccount bankAccount = ctx.getBean("BankAccount", BankAccount.class);

            System.out.println("=== Spring Core LabTask5: XML Autowiring (byType & byName) ===");
            System.out.println("Question 1 -> " + hospital);
            System.out.println("Question 2 -> " + order);
            System.out.println("Question 3 -> " + schoolClass);
            System.out.println("Question 4 -> " + foodOrder);
            System.out.println("Question 5 -> " + bankAccount);
        }
    }
}
