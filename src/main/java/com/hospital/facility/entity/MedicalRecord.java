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
@Table(name = "medical_records")
public class MedicalRecord {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recordId;
    private Long patientId;
    @NotBlank(message = "bloodGroup is required")
    @NotBlank(message = "bloodGroup is required")
    private String bloodGroup;
    private List<String> allergies;
    private List<String> chronicConditions;
    @NotBlank(message = "familyHistory is required")
    @NotBlank(message = "familyHistory is required")
    private String familyHistory;
    private List<String> immunizationHistory;
    private LocalDateTime createdAt;
    private LocalDateTime lastUpdatedAt;
}