package com.NIT.Exam1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.Exam1.model.Car;
import com.NIT.Exam1.model.Employee;
import com.NIT.Exam1.model.Mobile;
import com.NIT.Exam1.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for Exam1 XML injection modes and bean validation.
 */
class AppTest {

    @Test
    void wiresConstructorSetterByTypeAndByNameBeansCleanly() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            Product product = ctx.getBean("product", Product.class);
            assertEquals("Mobile", product.getProductName());
            assertEquals(12500.0, product.getPrice());

            Employee employee = ctx.getBean("employee", Employee.class);
            assertEquals("Vishal", employee.getEmployeeName());

            Car car = ctx.getBean("car", Car.class);
            assertEquals("V8", car.getEngine().getEngineType());

            Mobile mobile = ctx.getBean("mobile", Mobile.class);
            assertEquals("Lithium", mobile.getBattery().getBatteryType());
        }
    }

    @Test
    void rejectsInvalidValuesAndNullCollaborators() {
        assertThrows(IllegalArgumentException.class, () -> new Product(" ", "Phone", 100.0));
        assertThrows(IllegalArgumentException.class, () -> new Product("P1", "Phone", -1.0));

        Car car = new Car();
        assertThrows(NullPointerException.class, () -> car.setEngine(null));
    }
}
