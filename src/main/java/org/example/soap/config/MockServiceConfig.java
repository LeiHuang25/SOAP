package org.example.soap.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.example.soap.client.CalculatorClient;
import org.example.soap.service.MockCalculatorService;

@Configuration
public class MockServiceConfig {

    @Bean
    @Primary
    CalculatorClient calculatorClient() {
        return new MockCalculatorService();
    }
}