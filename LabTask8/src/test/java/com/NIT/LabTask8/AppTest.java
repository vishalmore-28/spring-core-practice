package com.NIT.LabTask8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask8.model.FoodOrder;
import com.NIT.LabTask8.model.MovieTicket;
import com.NIT.LabTask8.model.ProductOrder;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests verifying prototype bean scope and domain validation guards.
 */
class AppTest {

    @Test
    void createsDistinctPrototypeInstancesWithIndependentState() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            FoodOrder order1 = ctx.getBean("foodOrder", FoodOrder.class);
            FoodOrder order2 = ctx.getBean("foodOrder", FoodOrder.class);
            assertNotSame(order1, order2);
            order1.setOrderId(101);
            order1.setCustomerName("Vishal");
            order1.setFoodItem("Pizza");
            order1.setAmount(299.0);
            order2.setOrderId(102);
            order2.setCustomerName("Rahul");
            order2.setFoodItem("Burger");
            order2.setAmount(199.0);
            assertEquals("Pizza", order1.getFoodItem());
            assertEquals("Burger", order2.getFoodItem());

            MovieTicket t1 = ctx.getBean("movieTicket", MovieTicket.class);
            MovieTicket t2 = ctx.getBean("movieTicket", MovieTicket.class);
            assertNotSame(t1, t2);

            ProductOrder p1 = ctx.getBean("productOrder", ProductOrder.class);
            ProductOrder p2 = ctx.getBean("productOrder", ProductOrder.class);
            assertNotSame(p1, p2);
        }
    }

    @Test
    void rejectsInvalidIdsBlankTextAndNonPositiveAmounts() {
        FoodOrder order = new FoodOrder();
        assertThrows(IllegalArgumentException.class, () -> order.setOrderId(0));
        assertThrows(IllegalArgumentException.class, () -> order.setCustomerName(" "));
        assertThrows(IllegalArgumentException.class, () -> order.setAmount(-10.0));

        ProductOrder productOrder = new ProductOrder();
        assertThrows(IllegalArgumentException.class, () -> productOrder.setPrice(0.0));
    }
}
