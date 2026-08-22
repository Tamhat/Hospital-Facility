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
@Table(name = "diagnosiss")
public class Diagnosis {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long diagnosisId;
    @Min(value = 0, message = "encounterId cannot be negative")
    private Long encounterId;
    @NotBlank(message = "diagnosisCode is required")
    @NotBlank(message = "diagnosisCode is required")
    private String diagnosisCode;
    @NotBlank(message = "diagnosisName is required")
    @NotBlank(message = "diagnosisName is required")
    private String diagnosisName;
    @NotBlank(message = "severity is required")
    @NotBlank(message = "severity is required")
    private String severity;
    private LocalDate diagnosedDate;
}