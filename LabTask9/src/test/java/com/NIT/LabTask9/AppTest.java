package com.NIT.LabTask9;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests verifying singleton vs prototype scopes and bean validation.
 */
class AppTest {

    @Test
    void enforcesSingletonAndPrototypeScopesAcrossAllPairs() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            assertSame(ctx.getBean("bankAccount", BankAccount.class), ctx.getBean("bankAccount", BankAccount.class));
            assertNotSame(ctx.getBean("transaction", Transaction.class), ctx.getBean("transaction", Transaction.class));

            assertSame(ctx.getBean("shoppingCart", ShoppingCart.class), ctx.getBean("shoppingCart", ShoppingCart.class));
            assertNotSame(ctx.getBean("productOrder", ProductOrder.class), ctx.getBean("productOrder", ProductOrder.class));

            assertSame(ctx.getBean("hospital", Hospital.class), ctx.getBean("hospital", Hospital.class));
            assertNotSame(ctx.getBean("appointment", Appointment.class), ctx.getBean("appointment", Appointment.class));

            assertSame(ctx.getBean("restaurant", Restaurant.class), ctx.getBean("restaurant", Restaurant.class));
            assertNotSame(ctx.getBean("foodOrder", FoodOrder.class), ctx.getBean("foodOrder", FoodOrder.class));

            assertSame(ctx.getBean("company", Company.class), ctx.getBean("company", Company.class));
            assertNotSame(ctx.getBean("employeeProject", EmployeeProject.class),
                    ctx.getBean("employeeProject", EmployeeProject.class));
        }
    }

    @Test
    void rejectsBlankTextAndInvalidNumericFields() {
        BankAccount account = new BankAccount();
        assertThrows(IllegalArgumentException.class, () -> account.setAccountNumber(" "));
        assertThrows(IllegalArgumentException.class, () -> account.setBalance(-1.0));

        ProductOrder order = new ProductOrder();
        assertThrows(IllegalArgumentException.class, () -> order.setQuantity(0));
    }
}
