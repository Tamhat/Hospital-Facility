package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "prescriptions")
public class Prescription {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prescriptionId;
    @Min(value = 0, message = "encounterId cannot be negative")
    private Long encounterId;
    private Long patientId;
    private Long doctorId;
    private List<MedicineItem> medicines;
    @NotBlank(message = "instructions is required")
    @NotBlank(message = "instructions is required")
    private String instructions;
    private LocalDate prescribedDate;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private PrescriptionStatus status;

    public enum PrescriptionStatus {
        ACTIVE,
        DISPENSED,
        EXPIRED
    }

    public class MedicineItem {
        private Long medicineId;
        @NotBlank(message = "dosage is required")
    @NotBlank(message = "dosage is required")
    private String dosage;
        @NotBlank(message = "frequency is required")
    @NotBlank(message = "frequency is required")
    private String frequency;
        @NotBlank(message = "duration is required")
    @NotBlank(message = "duration is required")
    private String duration;
    }
}