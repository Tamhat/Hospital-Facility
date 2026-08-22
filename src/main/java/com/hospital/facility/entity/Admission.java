package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "admissions")
public class Admission {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long admissionId;
    private Long patientId;
    private Long wardId;
    private Long admittingDoctorId;
    private LocalDateTime admissionDate;
    @NotBlank(message = "admissionReason is required")
    @NotBlank(message = "admissionReason is required")
    private String admissionReason;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private AdmissionType admissionType;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private AdmissionStatus status;

    public enum AdmissionType {
        PLANNED,
        EMERGENCY
    }

    public enum AdmissionStatus {
        ADMITTED,
        UNDER_TREATMENT,
        READY_FOR_DISCHARGE,
        DISCHARGED
    }
}