package com.NIT.LabTask10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask10.model.BankAccount;
import com.NIT.LabTask10.model.Course;
import com.NIT.LabTask10.model.Doctor;
import com.NIT.LabTask10.model.Employee;
import com.NIT.LabTask10.model.MobilePhone;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for @PropertySource + @Value property injection and validation.
 */
class AppTest {

    @Test
    void injectsAllFiveBeansFromExternalPropertiesFiles() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            Employee employee = ctx.getBean("employee", Employee.class);
            assertEquals(101, employee.getEmployeeId());
            assertEquals("Software Engineering", employee.getDepartment());

            MobilePhone mobile = ctx.getBean("mobile", MobilePhone.class);
            assertEquals("Samsung", mobile.getBrand());
            assertEquals(125000.0, mobile.getPrice());

            BankAccount account = ctx.getBean("bankAccount", BankAccount.class);
            assertEquals("Savings", account.getAccountType());
            assertEquals(1000.0, account.getMinimumBalance());

            Course course = ctx.getBean("course", Course.class);
            assertEquals("Java", course.getCourseName());
            assertEquals(300000.0, course.getFees());

            Doctor doctor = ctx.getBean("doctor", Doctor.class);
            assertEquals("Dr. Sharma", doctor.getDoctorName());
            assertEquals("Dermatologist", doctor.getSpecialization());
        }
    }

    @Test
    void rejectsBlankStringsAndInvalidNumbers() {
        Employee employee = new Employee();
        assertThrows(IllegalArgumentException.class, () -> employee.setEmployeeId(0));
        assertThrows(IllegalArgumentException.class, () -> employee.setEmployeeName(" "));
        assertThrows(IllegalArgumentException.class, () -> employee.setSalary(-1.0));

        Doctor doctor = new Doctor();
        assertThrows(IllegalArgumentException.class, () -> doctor.setConsultationFee(-100.0));
    }
}
