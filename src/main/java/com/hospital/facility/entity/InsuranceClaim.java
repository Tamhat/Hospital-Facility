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
@Table(name = "insurance_claims")
public class InsuranceClaim {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long claimId;
    private Long policyId;
    private Long billId;
    @PositiveOrZero(message = "claimAmount must be positive or zero")
    private BigDecimal claimAmount;
    @PositiveOrZero(message = "approvedAmount must be positive or zero")
    private BigDecimal approvedAmount;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private ClaimStatus status;
    private LocalDateTime submittedAt;

    public enum ClaimStatus {
        SUBMITTED,
        UNDER_REVIEW,
        APPROVED,
        REJECTED,
        SETTLED
    }
}