package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "discharge_summarys")
public class DischargeSummary {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long summaryId;
    private Long admissionId;
    @NotBlank(message = "diagnosisSummary is required")
    @NotBlank(message = "diagnosisSummary is required")
    private String diagnosisSummary;
    @NotBlank(message = "treatmentGiven is required")
    @NotBlank(message = "treatmentGiven is required")
    private String treatmentGiven;
    @NotBlank(message = "dischargeCondition is required")
    @NotBlank(message = "dischargeCondition is required")
    private String dischargeCondition;
    @NotBlank(message = "followUpInstructions is required")
    @NotBlank(message = "followUpInstructions is required")
    private String followUpInstructions;
    private List<String> medicinesOnDischarge;
    private LocalDateTime dischargeDate;
}