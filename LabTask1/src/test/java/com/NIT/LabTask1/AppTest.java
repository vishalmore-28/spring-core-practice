package com.NIT.LabTask1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask1.model.Bank;
import com.NIT.LabTask1.model.Employee;
import com.NIT.LabTask1.model.Mobile;
import com.NIT.LabTask1.model.Product;
import com.NIT.LabTask1.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Unit tests for Spring XML bean wiring and domain setter validation in LabTask1.
 */
class AppTest {

    @Test
    void loadsAllConfiguredBeansFromApplicationContext() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            Employee emp = ctx.getBean("task1", Employee.class);
            assertNotNull(emp);
            assertEquals(101, emp.getEmployeeId());
            assertEquals("Vishal", emp.getEmployeeName());
            assertEquals("IT", emp.getDepartment());

            Student stu = ctx.getBean("task2", Student.class);
            assertNotNull(stu);
            assertEquals(101, stu.getRollNo());
            assertEquals("Vishal", stu.getName());
            assertEquals("IT", stu.getCourse());

            Product pro = ctx.getBean("task3", Product.class);
            assertNotNull(pro);
            assertEquals(12, pro.getProductId());
            assertEquals("Mobile", pro.getProductName());
            assertEquals(12500.0, pro.getPrice());

            Bank bank = ctx.getBean("task4", Bank.class);
            assertNotNull(bank);
            assertEquals(880684742738L, bank.getAccountNumber());
            assertEquals("Vishal", bank.getCustomerName());
            assertEquals(12500.0, bank.getBalance());

            Mobile mobile = ctx.getBean("task5", Mobile.class);
            assertNotNull(mobile);
            assertEquals(321, mobile.getMobileId());
            assertEquals("Samsung", mobile.getBrand());
            assertEquals(125000.0, mobile.getPrice());
        }
    }

    @Test
    void rejectsInvalidBeanPropertyValues() {
        Employee emp = new Employee();
        assertThrows(IllegalArgumentException.class, () -> emp.setEmployeeId(0));
        assertThrows(IllegalArgumentException.class, () -> emp.setEmployeeName("   "));

        Product product = new Product();
        assertThrows(IllegalArgumentException.class, () -> product.setProductId(-1));
        assertThrows(IllegalArgumentException.class, () -> product.setPrice(-10.0));

        Bank bank = new Bank();
        assertThrows(IllegalArgumentException.class, () -> bank.setBalance(null));
        assertThrows(IllegalArgumentException.class, () -> bank.setBalance(-500.0));

        Mobile mobile = new Mobile();
        assertThrows(IllegalArgumentException.class, () -> mobile.setBrand(""));
        assertThrows(IllegalArgumentException.class, () -> mobile.setPrice(Double.NaN));
    }
}
