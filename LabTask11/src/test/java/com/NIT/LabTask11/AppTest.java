package com.NIT.LabTask11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask11.model.Account;
import com.NIT.LabTask11.model.Employee;
import com.NIT.LabTask11.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for <context:property-placeholder> @Value injection and validation.
 */
class AppTest {

    @Test
    void loadsEmployeeProductAndAccountFromPropertiesFiles() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            Employee employee = ctx.getBean("employee", Employee.class);
            assertEquals(101, employee.getId());
            assertEquals("Hyderabad", employee.getCity());

            Product product = ctx.getBean("product", Product.class);
            assertEquals(120000.0, product.getPrice());
            assertEquals(13, product.getStock());

            Account account = ctx.getBean("account", Account.class);
            assertEquals("Vishal", account.getAccountHolderName());
            assertEquals(1000.0, account.getBalance());
        }
    }

    @Test
    void rejectsBlankTextAndNegativeNumericValues() {
        Product product = new Product();
        assertThrows(IllegalArgumentException.class, () -> product.setProductId(0));
        assertThrows(IllegalArgumentException.class, () -> product.setStock(-1));
        assertThrows(IllegalArgumentException.class, () -> product.setPrice(-10.0));

        Account account = new Account();
        assertThrows(IllegalArgumentException.class, () -> account.setAccountHolderName(" "));
        assertThrows(IllegalArgumentException.class, () -> account.setBalance(-50.0));
    }
}
