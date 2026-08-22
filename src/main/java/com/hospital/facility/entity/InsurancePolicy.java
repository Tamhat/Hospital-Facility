package com.hospital.facility.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InsurancePolicy {

    private Long policyId;
    private Long patientId;
    private String insuranceProvider;
    private String policyNumber;
    private BigDecimal coverageLimit;
    private LocalDate validFrom;
    private LocalDate validTo;
}