package com.payments.dto;

import java.math.BigDecimal;

public record Payment(
                String id,
                BigDecimal amount,
                String currency,
                String type,
                String fromAccount,
                String toAccount) {
}
