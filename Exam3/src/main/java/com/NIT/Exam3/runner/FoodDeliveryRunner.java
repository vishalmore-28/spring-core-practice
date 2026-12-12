package com.NIT.Exam3.runner;

import com.NIT.Exam3.processor.OrderProcessor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("foodDeliveryRunner")
public class FoodDeliveryRunner implements CommandLineRunner {

    private final OrderProcessor orderProcessor;
    private final double defaultAmount;
    private final String defaultStatus;

    public FoodDeliveryRunner(
            OrderProcessor orderProcessor,
            @Value("${order.amount}") double defaultAmount,
            @Value("${order.status}") String defaultStatus) {
        this.orderProcessor = orderProcessor;
        this.defaultAmount = defaultAmount;
        this.defaultStatus = defaultStatus;
    }

    @Override
    public void run(String... args) {
        String orderId = (args != null && args.length > 0) ? args[0] : "ORD-101";
        System.out.println("Runner Status: " + defaultStatus + " -> "
                + orderProcessor.processOrder(orderId, defaultAmount));
    }
}
