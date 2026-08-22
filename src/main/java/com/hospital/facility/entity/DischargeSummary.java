package com.hospital.facility.entity;

import java.time.LocalDateTime;
import java.util.List;

public class DischargeSummary {

    private Long summaryId;
    private Long admissionId;
    private String diagnosisSummary;
    private String treatmentGiven;
    private String dischargeCondition;
    private String followUpInstructions;
    private List<String> medicinesOnDischarge;
    private LocalDateTime dischargeDate;
}