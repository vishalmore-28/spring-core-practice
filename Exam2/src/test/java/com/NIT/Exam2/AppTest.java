package com.NIT.Exam2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.Exam2.model.Cab;
import com.NIT.Exam2.model.Course;
import com.NIT.Exam2.model.Employee;
import com.NIT.Exam2.model.Manager;
import com.NIT.Exam2.model.Order;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for Exam2 hybrid wiring, collections, prototype scopes, and validation.
 */
class AppTest {

    @Test
    void wiresHybridEmployeeCourseAndPrototypeBeansCleanly() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            Employee emp = ctx.getBean("employee", Employee.class);
            assertEquals("Arun", emp.getManager().getManagerName());
            assertEquals(2, emp.getProjects().size());
            assertEquals("Spring Core", emp.getProjects().get(0).getTechnology());

            Course course = ctx.getBean("course", Course.class);
            assertEquals(3, course.getTopics().size());

            assertNotSame(ctx.getBean("order", Order.class), ctx.getBean("order", Order.class));
            assertNotSame(ctx.getBean("cab", Cab.class), ctx.getBean("cab", Cab.class));
        }
    }

    @Test
    void rejectsInvalidEmployeeAndEmptyProjectLists() {
        Manager manager = new Manager();
        manager.setManagerId(1);
        manager.setManagerName("Arun");

        assertThrows(IllegalArgumentException.class, () -> new Employee(0, "Vishal", "Dev", manager));
        Employee emp = new Employee(1, "Vishal", "Dev", manager);
        assertThrows(IllegalArgumentException.class, () -> emp.setProjects(List.of()));
    }
}
