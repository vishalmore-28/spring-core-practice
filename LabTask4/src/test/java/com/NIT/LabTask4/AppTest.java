package com.NIT.LabTask4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask4.model.Department;
import com.NIT.LabTask4.model.Employee;
import com.NIT.LabTask4.model.Hospital;
import com.NIT.LabTask4.model.Laptop;
import com.NIT.LabTask4.model.Order;
import com.NIT.LabTask4.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for Spring XML autowiring (byName & byType) and bean validation in LabTask4.
 */
class AppTest {

    @Test
    void autowiresAllFiveBeanPairsByNameAndByType() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            Employee emp = ctx.getBean("Employee", Employee.class);
            assertNotNull(emp.getDepartment());
            assertEquals("Java Development", emp.getDepartment().getDepartmentName());

            Order order = ctx.getBean("order", Order.class);
            assertNotNull(order.getPayment());
            assertEquals("UPI", order.getPayment().getPaymentMode());

            Student student = ctx.getBean("Student", Student.class);
            assertNotNull(student.getCourse());
            assertEquals("CSE", student.getCourse().getCourseName());

            Hospital hospital = ctx.getBean("hospital", Hospital.class);
            assertNotNull(hospital.getDoctor());
            assertEquals("Eye Specialist", hospital.getDoctor().getSpecialization());

            Laptop laptop = ctx.getBean("Laptop", Laptop.class);
            assertNotNull(laptop.getProcessor());
            assertEquals("i5", laptop.getProcessor().getProcessorName());
        }
    }

    @Test
    void rejectsInvalidPropertyAndCollaboratorValues() {
        Employee emp = new Employee();
        assertThrows(IllegalArgumentException.class, () -> emp.setEmployeeId(0));
        assertThrows(IllegalArgumentException.class, () -> emp.setEmployeeName(" "));
        assertThrows(NullPointerException.class, () -> emp.setDepartment(null));

        Department dept = new Department();
        assertThrows(IllegalArgumentException.class, () -> dept.setDepartmentId(null));

        Order order = new Order();
        assertThrows(NullPointerException.class, () -> order.setPayment(null));

        Laptop laptop = new Laptop();
        assertThrows(IllegalArgumentException.class, () -> laptop.setLaptopId(-1));
        assertThrows(NullPointerException.class, () -> laptop.setProcessor(null));
    }
}
