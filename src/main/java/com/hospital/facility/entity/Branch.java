package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "branchs")
public class Branch {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long branchId;
    private Long networkId;
    @NotBlank(message = "branchName is required")
    @NotBlank(message = "branchName is required")
    private String branchName;
    private String address;
    @NotBlank(message = "city is required")
    @NotBlank(message = "city is required")
    private String city;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private BranchType branchType;
    private Integer totalBeds;
    @NotBlank(message = "licenseNumber is required")
    @NotBlank(message = "licenseNumber is required")
    private String licenseNumber;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private BranchStatus status;

    public enum BranchType {
        GENERAL,
        SPECIALTY,
        EMERGENCY
    }

    public enum BranchStatus {
        ACTIVE,
        UNDER_MAINTENANCE,
        CLOSED
    }
}