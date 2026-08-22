package com.hospital.facility.entity;

import java.time.LocalDate;

public class Inventory {

    private Long inventoryId;
    private Long branchId;
    private Long medicineId;
    private Integer stockQuantity;
    private LocalDate expiryDate;
    private String batchNumber;
    private Integer reorderThreshold;
}