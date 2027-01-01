package com.flipkart.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import com.flipkart.payment.Card;

import com.flipkart.payment.*;

@Configuration
@ComponentScan(basePackages = "com.flipkart")
@PropertySource({
    "classpath:phonepe.properties",
    "classpath:paytm.properties",
    "classpath:gpay.properties",
    "classpath:card.properties"
})
public class AppConfig {

    @Bean
    public PhonePe phonePe(Environment env) {
        return new PhonePe(
            env.getProperty("phonepe.qr"),
            env.getProperty("phonepe.expected")
        );
    }

    @Bean
    public Paytm paytm(Environment env) {
        return new Paytm(
            env.getProperty("paytm.qr"),
            env.getProperty("paytm.expected")
        );
    }

    @Bean
    public GPay gpay(Environment env) {
        return new GPay(
            env.getProperty("gpay.qr"),
            env.getProperty("gpay.expected")
        );
    }

    @Bean
    @Primary
    public Card hdfcCard(Environment env) {
        return new Card(
            env.getProperty("card.bank"),
            env.getProperty("card.expectedBank"),
            env.getProperty("card.number")
        );
    }

    @Bean
    public Card anotherCard(Environment env) {
        return new Card(
            env.getProperty("card.bank"),
            env.getProperty("card.expectedBank"),
            env.getProperty("card.number")
        );
    }
}