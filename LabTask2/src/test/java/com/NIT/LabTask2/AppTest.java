package com.NIT.LabTask2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask2.model.BankAccount;
import com.NIT.LabTask2.model.Book;
import com.NIT.LabTask2.model.Car;
import com.NIT.LabTask2.model.Employee;
import com.NIT.LabTask2.model.Mobile;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Unit tests for Spring XML constructor injection and immutable bean validation.
 */
class AppTest {

    @Test
    void loadsAllConstructorInjectedBeans() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            Employee emp = ctx.getBean("Question1", Employee.class);
            assertNotNull(emp);
            assertEquals(101, emp.getEmployeeId());
            assertEquals("Vishal", emp.getEmployeeName());
            assertEquals(25900.0, emp.getSalary());

            Book book = ctx.getBean("Question2", Book.class);
            assertNotNull(book);
            assertEquals(102, book.getBookId());
            assertEquals("Can't Hurt Me", book.getBookName());
            assertEquals("David Goggins", book.getAuthor());

            Car car = ctx.getBean("Question3", Car.class);
            assertNotNull(car);
            assertEquals(1001, car.getCarId());
            assertEquals("Scorpio", car.getModel());
            assertEquals(2000000.0, car.getPrice());

            BankAccount bank = ctx.getBean("Question4", BankAccount.class);
            assertNotNull(bank);
            assertEquals(1234L, bank.getAccountNumber());
            assertEquals("Vishal", bank.getCustomerName());
            assertEquals(1234.0, bank.getBalance());

            Mobile mobile = ctx.getBean("Question5", Mobile.class);
            assertNotNull(mobile);
            assertEquals(1234, mobile.getMobileId());
            assertEquals("Samsung", mobile.getBrand());
            assertEquals(125000.0, mobile.getPrice());
        }
    }

    @Test
    void rejectsInvalidConstructorArguments() {
        assertThrows(IllegalArgumentException.class, () -> new Employee(0, "Vishal", 25900.0));
        assertThrows(IllegalArgumentException.class, () -> new Employee(101, " ", 25900.0));
        assertThrows(IllegalArgumentException.class, () -> new Employee(101, "Vishal", null));

        assertThrows(IllegalArgumentException.class, () -> new Book(102, "", "David Goggins"));
        assertThrows(IllegalArgumentException.class, () -> new Car(1001, "Scorpio", -100.0));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(-1L, "Vishal", 1234.0));
        assertThrows(IllegalArgumentException.class, () -> new Mobile(1234, "Samsung", Double.NaN));
    }
}
