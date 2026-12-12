package com.NIT.Exam3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.NIT.Exam3.processor.OrderProcessor;
import com.NIT.Exam3.service.CreditCard;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * JUnit 5 tests for Exam3 component scanning, @Qualifier wiring, and order validation.
 */
class AppTest {

    @Test
    void wiresUpiStrategyByQualifierAndProcessesAllPaymentModes() {
        try (ConfigurableApplicationContext ctx = new ClassPathXmlApplicationContext(App.CONFIG_LOCATION)) {
            OrderProcessor processor = ctx.getBean("orderProcessor", OrderProcessor.class);
            String result = processor.processOrder("ORD-100", 123.0);
            assertTrue(result.contains("Paid Rs.123.0 via UPI"));
            assertTrue(result.contains("Strategy=UPI"));

            OrderProcessor cardProcessor = new OrderProcessor(ctx.getBean("creditCard", CreditCard.class));
            assertEquals("Order ORD-200 | Paid Rs.500.0 via Credit Card | Strategy=CreditCard",
                    cardProcessor.processOrder("ORD-200", 500.0));
        }
    }

    @Test
    void rejectsInvalidOrdersAmountsAndNullServices() {
        assertThrows(NullPointerException.class, () -> new OrderProcessor(null));
        OrderProcessor processor = new OrderProcessor(new CreditCard());
        assertThrows(IllegalArgumentException.class, () -> processor.processOrder(" ", 100.0));
        assertThrows(IllegalArgumentException.class, () -> processor.processOrder("ORD-1", 0.0));
    }
}
