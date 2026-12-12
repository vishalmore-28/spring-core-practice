package com.NIT.LabTask12;

import com.NIT.LabTask12.manager.DeliveryManager;
import com.NIT.LabTask12.manager.FoodOrderService;
import com.NIT.LabTask12.manager.NotificationManager;
import com.NIT.LabTask12.manager.OrderService;
import com.NIT.LabTask12.manager.ReportService;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Entry point demonstrating @Autowired + @Qualifier disambiguation across
 * five multi-implementation service hierarchies.
 */
public class App {

    static final String CONFIG_LOCATION = "com/NIT/LabTask12/ApplicationContext.xml";

    public static void main(String[] args) {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(CONFIG_LOCATION)) {
            System.out.println("=== Spring Core LabTask12: @Autowired & @Qualifier ===");
            System.out.println("Q1 OrderService -> " + ctx.getBean("orderService", OrderService.class).makePayment());
            System.out.println("Q2 NotificationManager -> "
                    + ctx.getBean("notificationManager", NotificationManager.class).notifyUser());
            System.out.println("Q3 DeliveryManager -> "
                    + ctx.getBean("deliveryManager", DeliveryManager.class).dispatchOrder());
            System.out.println("Q4 ReportService -> "
                    + ctx.getBean("reportService", ReportService.class).generate());
            System.out.println("Q5 FoodOrderService -> "
                    + ctx.getBean("foodOrderService", FoodOrderService.class).deliverOrder());
        }
    }
}
