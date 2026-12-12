package com.NIT.ClassTask.config;

import com.NIT.ClassTask.service.Card;
import com.NIT.ClassTask.service.GPay;
import com.NIT.ClassTask.service.IPayment;
import com.NIT.ClassTask.service.Paytm;
import com.NIT.ClassTask.service.PhonePay;
import com.NIT.ClassTask.service.ShoppingPayment;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.core.env.Environment;

/**
 * Java-based Spring configuration loading multiple property files via Environment.
 */
@Configuration
@PropertySources({
        @PropertySource("classpath:com/NIT/ClassTask/OnlinePaymentApp.properties"),
        @PropertySource("classpath:com/NIT/ClassTask/ICICI.properties"),
        @PropertySource("classpath:com/NIT/ClassTask/SBI.properties")
})
public class ShoppingConfiguration {

    @Bean
    public Paytm paytm(Environment env) {
        Paytm paytm = new Paytm();
        paytm.setQrCode(env.getRequiredProperty("paytmQrCode"));
        paytm.setName(env.getRequiredProperty("merchantName"));
        return paytm;
    }

    @Bean
    public PhonePay phonePay(Environment env) {
        PhonePay phonePay = new PhonePay();
        phonePay.setQrCode(env.getRequiredProperty("phonePayQrCode"));
        phonePay.setName(env.getRequiredProperty("merchantName"));
        return phonePay;
    }

    @Bean
    public GPay gpay(Environment env) {
        GPay gpay = new GPay();
        gpay.setQrCode(env.getRequiredProperty("gpayQrCode"));
        gpay.setName(env.getRequiredProperty("merchantName"));
        return gpay;
    }

    @Bean
    public Card iciciCard(Environment env) {
        Card card = new Card();
        card.setCardName(env.getRequiredProperty("icici.cardName"));
        card.setCardNumber(env.getRequiredProperty("icici.cardNumber"));
        return card;
    }

    @Bean
    public Card sbiCard(Environment env) {
        Card card = new Card();
        card.setCardName(env.getRequiredProperty("sbi.cardName"));
        card.setCardNumber(env.getRequiredProperty("sbi.cardNumber"));
        return card;
    }

    @Bean
    public ShoppingPayment shoppingPayment(@Qualifier("gpay") IPayment payment) {
        return new ShoppingPayment(payment);
    }
}
