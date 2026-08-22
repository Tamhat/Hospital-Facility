package com.hospital.facility.entity;

import java.time.LocalDateTime;
import java.util.List;

public class PharmacyOrder {

    private Long orderId;
    private Long prescriptionId;
    private Long patientId;
    private List<DispensedItem> dispensedItems;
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
        private Integer quantity;
        private String batchNumber;
    }
}