package com.NIT.LabTask9;

import com.NIT.LabTask9.model.Appointment;
import com.NIT.LabTask9.model.BankAccount;
import com.NIT.LabTask9.model.Company;
import com.NIT.LabTask9.model.EmployeeProject;
import com.NIT.LabTask9.model.FoodOrder;
import com.NIT.LabTask9.model.Hospital;
import com.NIT.LabTask9.model.ProductOrder;
import com.NIT.LabTask9.model.Restaurant;
import com.NIT.LabTask9.model.ShoppingCart;
import com.NIT.LabTask9.model.Transaction;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point comparing Spring singleton vs prototype bean scopes across
 * five domain pairs.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask9/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core LabTask9: Singleton vs Prototype Scopes ===");

            printScopePair("Q1 BankAccount (singleton)", ctx.getBean("bankAccount", BankAccount.class),
                    ctx.getBean("bankAccount", BankAccount.class));
            printScopePair("Q1 Transaction (prototype)", ctx.getBean("transaction", Transaction.class),
                    ctx.getBean("transaction", Transaction.class));

            printScopePair("Q2 ShoppingCart (singleton)", ctx.getBean("shoppingCart", ShoppingCart.class),
                    ctx.getBean("shoppingCart", ShoppingCart.class));
            printScopePair("Q2 ProductOrder (prototype)", ctx.getBean("productOrder", ProductOrder.class),
                    ctx.getBean("productOrder", ProductOrder.class));

            printScopePair("Q3 Hospital (singleton)", ctx.getBean("hospital", Hospital.class),
                    ctx.getBean("hospital", Hospital.class));
            printScopePair("Q3 Appointment (prototype)", ctx.getBean("appointment", Appointment.class),
                    ctx.getBean("appointment", Appointment.class));

            printScopePair("Q4 Restaurant (singleton)", ctx.getBean("restaurant", Restaurant.class),
                    ctx.getBean("restaurant", Restaurant.class));
            printScopePair("Q4 FoodOrder (prototype)", ctx.getBean("foodOrder", FoodOrder.class),
                    ctx.getBean("foodOrder", FoodOrder.class));

            printScopePair("Q5 Company (singleton)", ctx.getBean("company", Company.class),
                    ctx.getBean("company", Company.class));
            printScopePair("Q5 EmployeeProject (prototype)", ctx.getBean("employeeProject", EmployeeProject.class),
                    ctx.getBean("employeeProject", EmployeeProject.class));
        }
    }

    private static void printScopePair(String label, Object first, Object second) {
        System.out.println(label + " -> sameRef=" + (first == second) + " | " + first);
    }
}
