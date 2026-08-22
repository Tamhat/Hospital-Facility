package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "bills")
public class Bill {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long billId;
    private Long patientId;
    private Long referenceId;
    private List<BillLineItem> lineItems;
    @PositiveOrZero(message = "totalAmount must be positive or zero")
    private BigDecimal totalAmount;
    @PositiveOrZero(message = "insuranceCoveredAmount must be positive or zero")
    private BigDecimal insuranceCoveredAmount;
    @PositiveOrZero(message = "patientPayableAmount must be positive or zero")
    private BigDecimal patientPayableAmount;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private BillStatus status;

    public enum BillStatus {
        PENDING,
        PARTIALLY_PAID,
        PAID,
        INSURANCE_PENDING
    }

    public class BillLineItem {
        @NotBlank(message = "category is required")
    @NotBlank(message = "category is required")
    private String category;
        private String description;
        @PositiveOrZero(message = "amount must be positive or zero")
    private BigDecimal amount;
    }
}