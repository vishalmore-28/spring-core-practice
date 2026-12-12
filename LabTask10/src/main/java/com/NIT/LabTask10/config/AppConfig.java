package com.NIT.LabTask10.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

/**
 * Loads external properties files into the Spring Environment for @Value injection.
 */
@Configuration
@PropertySource("classpath:bank.properties")
@PropertySource("classpath:doctor.properties")
@PropertySource("classpath:course.properties")
@PropertySource("classpath:employee.properties")
@PropertySource("classpath:mobile.properties")
public class AppConfig {

    @Bean
    public static PropertySourcesPlaceholderConfigurer propertyConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }
}
