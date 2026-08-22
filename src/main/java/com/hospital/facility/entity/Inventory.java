package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "inventorys")
public class Inventory {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long inventoryId;
    private Long branchId;
    private Long medicineId;
    @Min(value = 0, message = "stockQuantity cannot be negative")
    private Integer stockQuantity;
    private LocalDate expiryDate;
    @NotBlank(message = "batchNumber is required")
    @NotBlank(message = "batchNumber is required")
    private String batchNumber;
    private Integer reorderThreshold;
}