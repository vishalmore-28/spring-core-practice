package com.pack1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.pack1.model.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests verifying Spring XML wiring and setter validation in SpringCoreDemo.
 */
class MainTest {

    @Test
    void loadsEmployeeBeanFromApplicationContext() {
        try (ConfigurableApplicationContext context = new ClassPathXmlApplicationContext(Main.CONFIG_LOCATION)) {
            Employee emp = context.getBean("emp", Employee.class);
            assertNotNull(emp);
            assertEquals(101, emp.getEmployeeId());
            assertEquals("Vishal", emp.getEmployeeName());
            assertEquals(50000.0, emp.getEmployeeSalary());
            assertEquals(
                "Employee [employeeId=101, employeeName=Vishal, employeeSalary=50000.0]",
                emp.toString()
            );
        }
    }

    @Test
    void rejectsInvalidEmployeeProperties() {
        Employee emp = new Employee();
        assertThrows(IllegalArgumentException.class, () -> emp.setEmployeeId(0));
        assertThrows(IllegalArgumentException.class, () -> emp.setEmployeeName("   "));
        assertThrows(IllegalArgumentException.class, () -> emp.setEmployeeName(null));
        assertThrows(IllegalArgumentException.class, () -> emp.setEmployeeSalary(-1.0));
        assertThrows(IllegalArgumentException.class, () -> emp.setEmployeeSalary(Double.NaN));
    }
}
