package com.NIT.LabTask12;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.LabTask12.manager.DeliveryManager;
import com.NIT.LabTask12.manager.FoodOrderService;
import com.NIT.LabTask12.manager.NotificationManager;
import com.NIT.LabTask12.manager.OrderService;
import com.NIT.LabTask12.manager.ReportService;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests verifying @Autowired + @Qualifier bean resolution and null guards.
 */
class AppTest {

    @Test
    void wiresQualifiedStrategyImplementationsAcrossAllFiveManagers() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            assertEquals("Payment done using UPI",
                    ctx.getBean("orderService", OrderService.class).makePayment());
            assertEquals("Notification sent using SMS Notification",
                    ctx.getBean("notificationManager", NotificationManager.class).notifyUser());
            assertEquals("Product delivered using Drone",
                    ctx.getBean("deliveryManager", DeliveryManager.class).dispatchOrder());
            assertEquals("Excel report generated successfully.",
                    ctx.getBean("reportService", ReportService.class).generate());
            assertEquals("Food delivered using Zomato",
                    ctx.getBean("foodOrderService", FoodOrderService.class).deliverOrder());
        }
    }

    @Test
    void rejectsNullCollaboratorsInManagers() {
        OrderService orderService = new OrderService();
        assertThrows(NullPointerException.class, () -> orderService.setPaymentService(null));

        FoodOrderService foodOrderService = new FoodOrderService();
        assertThrows(NullPointerException.class, () -> foodOrderService.setFoodDeliveryService(null));
    }
}
