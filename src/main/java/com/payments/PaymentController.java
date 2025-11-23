package com.payments;

import com.payments.dto.Payment;
import com.payments.dto.PaymentResponse;
import com.payments.service.PaymentService;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/makePayment")
    public ResponseEntity<PaymentResponse> makePayment(@RequestBody Payment payment) {
        return paymentService.processPayment(payment);
    }

    @PostMapping("/notification")
    public void notification(@RequestBody String message) {
        paymentService.handleNotification(message);
    }
}
