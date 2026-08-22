package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "insurance_policys")
public class InsurancePolicy {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long policyId;
    private Long patientId;
    @NotBlank(message = "insuranceProvider is required")
    @NotBlank(message = "insuranceProvider is required")
    private String insuranceProvider;
    @NotBlank(message = "policyNumber is required")
    @NotBlank(message = "policyNumber is required")
    private String policyNumber;
    private BigDecimal coverageLimit;
    private LocalDate validFrom;
    private LocalDate validTo;
}