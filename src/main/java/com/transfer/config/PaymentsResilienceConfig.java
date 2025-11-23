package com.transfer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.retry.RetryPolicy;
import org.springframework.core.retry.RetryTemplate;
import org.springframework.web.client.HttpServerErrorException;

import java.time.Duration;

@Configuration
public class PaymentsResilienceConfig {

    @Bean
    public RetryTemplate retryTemplate() {
        RetryPolicy retryPolicy = RetryPolicy.builder()
                .includes(HttpServerErrorException.class) // Specify the exceptions that should trigger a retry
                .maxRetries(3) // Set the maximum number of retry attempts
                .delay(Duration.ofMillis(10)) // Set the initial delay between retries
                .multiplier(2.0) // Set the multiplier for exponential backoff
                .build();
        return new RetryTemplate(retryPolicy);
    }
}
