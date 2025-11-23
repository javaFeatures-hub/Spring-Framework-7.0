package com.transfer.service.impl;

import com.payments.dto.Payment;
import com.transfer.service.TransferService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.retry.RetryTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class TransferServiceImpl implements TransferService {

    private static final Logger logger = LoggerFactory.getLogger(TransferServiceImpl.class);

    private final RestClient restClient;
    private final RetryTemplate retryTemplate;

    public TransferServiceImpl(RestClient.Builder restClientBuilder, RetryTemplate retryTemplate) {
        this.restClient = restClientBuilder.baseUrl("http://localhost:8080").build();
        this.retryTemplate = retryTemplate;
    }

    @Override
    public String initiateTransfer(Payment payment) {
        try {
            return retryTemplate.execute(() -> restClient.post()
                    .uri("/payments/makePayment")
                    .body(payment)
                    .retrieve()
                    .body(String.class));
        } catch (Exception e) {
            logger.error("Error during transfer", e);
            throw new RuntimeException("Transfer failed after retries", e);
        }
    }
}
