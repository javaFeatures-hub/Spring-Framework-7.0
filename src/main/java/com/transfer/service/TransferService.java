package com.transfer.service;

import com.payments.dto.Payment;

public interface TransferService {
    String initiateTransfer(Payment payment);
}
