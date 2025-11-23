package com.payments.service;

import com.payments.dto.Payment;
import com.payments.dto.PaymentResponse;
import org.springframework.http.ResponseEntity;

public interface PaymentService {
    ResponseEntity<PaymentResponse> processPayment(Payment payment);

    void handleNotification(String message);
}
