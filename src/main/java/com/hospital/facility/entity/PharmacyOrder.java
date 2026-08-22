package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "pharmacy_orders")
public class PharmacyOrder {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    private Long prescriptionId;
    private Long patientId;
    private List<DispensedItem> dispensedItems;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private PharmacyOrderStatus status;
    private LocalDateTime dispensedAt;

    public enum PharmacyOrderStatus {
        PENDING,
        DISPENSED,
        PARTIALLY_DISPENSED,
        OUT_OF_STOCK
    }

    public class DispensedItem {
        private Long medicineId;
        @Min(value = 0, message = "quantity cannot be negative")
    private Integer quantity;
        @NotBlank(message = "batchNumber is required")
    @NotBlank(message = "batchNumber is required")
    private String batchNumber;
    }
}