package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "payments")
public class Payment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;
    private Long billId;
    @PositiveOrZero(message = "amount must be positive or zero")
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;
    @NotBlank(message = "transactionRef is required")
    @NotBlank(message = "transactionRef is required")
    private String transactionRef;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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