package com.payments.service.impl;

import com.payments.dto.Payment;
import com.payments.dto.PaymentResponse;
import com.payments.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.Random;

@Service
public class PaymentServiceImpl implements PaymentService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentServiceImpl.class);
    private final Random random = new Random();

    @Override
    public ResponseEntity<PaymentResponse> processPayment(Payment payment) {
        logger.info("Processing payment: {}", payment);

        // Simulate random 500 error
        if (random.nextInt(10) < 5) {
            logger.error("Simulating HTTP 500 error to demonstrate retry");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

        String referenceNumber = UUID.randomUUID().toString();
        return ResponseEntity.ok(new PaymentResponse("SUCCESS", referenceNumber));
    }

    @Override
    public void handleNotification(String message) {
        logger.info("Received notification: {}", message);
    }
}
