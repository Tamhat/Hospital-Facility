package com.hospital.facility.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {

    private Long paymentId;
    private Long billId;
    private BigDecimal amount;
    private PaymentMode paymentMode;
    private String transactionRef;
    private PaymentStatus status;
    private LocalDateTime paidAt;

    public enum PaymentMode {
        CASH,
        CARD,
        MOBILE_BANKING,
        BANK_TRANSFER
    }

    public enum PaymentStatus {
        INITIATED,
        SUCCESS,
        FAILED,
        REFUNDED
    }
}
