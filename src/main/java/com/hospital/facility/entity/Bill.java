package com.hospital.facility.entity;

import java.math.BigDecimal;
import java.util.List;

public class Bill {

    private Long billId;
    private Long patientId;
    private Long referenceId;
    private List<BillLineItem> lineItems;
    private BigDecimal totalAmount;
    private BigDecimal insuranceCoveredAmount;
    private BigDecimal patientPayableAmount;
    private BillStatus status;

    public enum BillStatus {
        PENDING,
        PARTIALLY_PAID,
        PAID,
        INSURANCE_PENDING
    }

    public class BillLineItem {
        private String category;
        private String description;
        private BigDecimal amount;
    }
}