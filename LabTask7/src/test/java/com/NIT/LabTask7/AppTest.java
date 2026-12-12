package com.NIT.LabTask7;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask7.model.Doctor;
import com.NIT.LabTask7.model.Student;
import com.NIT.LabTask7.service.College;
import com.NIT.LabTask7.service.Company;
import com.NIT.LabTask7.service.Hospital;
import com.NIT.LabTask7.service.ShoppingCart;
import com.NIT.LabTask7.service.TrainingInstitute;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for Spring XML object-collection injection and bean validation.
 */
class AppTest {

    @Test
    void injectsAllFiveObjectCollectionsCleanly() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            College college = ctx.getBean("college", College.class);
            assertEquals(2, college.getStudents().size());
            assertEquals("Rahul", college.getStudents().get(1).getStudentName());

            Company company = ctx.getBean("company", Company.class);
            assertEquals("Development", company.getEmployees().iterator().next().getDepartment());

            ShoppingCart cart = ctx.getBean("shoppingCart", ShoppingCart.class);
            assertEquals("Mobile", cart.getProducts().get(0).getProductName());

            Hospital hospital = ctx.getBean("hospital", Hospital.class);
            Doctor doc = hospital.getDoctors().get(101);
            assertEquals("Cardiologist", doc.getSpecialization());

            TrainingInstitute institute = ctx.getBean("trainingInstitute", TrainingInstitute.class);
            assertEquals(6, institute.getCourses().get(0).getDuration());
        }
    }

    @Test
    void rejectsInvalidDomainFieldsAndEmptyCollections() {
        Student student = new Student();
        assertThrows(IllegalArgumentException.class, () -> student.setStudentId(0));
        assertThrows(IllegalArgumentException.class, () -> student.setStudentName(" "));
        assertThrows(IllegalArgumentException.class, () -> student.setMarks(-5.0));

        College college = new College();
        assertThrows(IllegalArgumentException.class, () -> college.setStudents(List.of()));
    }
}
