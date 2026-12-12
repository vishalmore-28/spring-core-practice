package com.NIT.ClassTask;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.NIT.ClassTask.config.ShoppingConfiguration;
import com.NIT.ClassTask.service.Card;
import com.NIT.ClassTask.service.GPay;
import com.NIT.ClassTask.service.Paytm;
import com.NIT.ClassTask.service.PhonePay;
import com.NIT.ClassTask.service.ShoppingPayment;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * JUnit 5 tests for @Configuration, @PropertySources, and payment verification.
 */
class AppTest {

    @Test
    void loadsAllPaymentProvidersAndProcessesVerifiedCheckouts() {
        try (AnnotationConfigApplicationContext ctx =
                     new AnnotationConfigApplicationContext(ShoppingConfiguration.class)) {
            assertTrue(ctx.getBean(ShoppingPayment.class).checkout(1499.0).contains("GPay"));
            assertTrue(ctx.getBean("paytm", Paytm.class).verifyPayment());
            assertTrue(ctx.getBean("phonePay", PhonePay.class).verifyPayment());
            assertTrue(ctx.getBean("gpay", GPay.class).verifyPayment());
            assertEquals("ICICI_DebitCard", ctx.getBean("iciciCard", Card.class).getCardName());
            assertEquals("SBI_DebitCard", ctx.getBean("sbiCard", Card.class).getCardName());
        }
    }

    @Test
    void rejectsInvalidCardNumbersAndNonPositiveAmounts() {
        Card card = new Card();
        assertThrows(IllegalArgumentException.class, () -> card.setCardNumber("123"));
        assertThrows(IllegalArgumentException.class, () -> card.processPayment(0.0));
    }
}
