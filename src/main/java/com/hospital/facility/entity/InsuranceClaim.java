package com.hospital.facility.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class InsuranceClaim {

    private Long claimId;
    private Long policyId;
    private Long billId;
    private BigDecimal claimAmount;
    private BigDecimal approvedAmount;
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