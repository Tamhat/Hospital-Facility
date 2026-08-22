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
@Table(name = "encounters")
public class Encounter {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Min(value = 0, message = "encounterId cannot be negative")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long encounterId;
    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private LocalDateTime encounterDate;
    @NotBlank(message = "chiefComplaint is required")
    @NotBlank(message = "chiefComplaint is required")
    private String chiefComplaint;
    private String clinicalNotes;
    @NotBlank(message = "vitalsSnapshot is required")
    @NotBlank(message = "vitalsSnapshot is required")
    private String vitalsSnapshot;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private EncounterType encounterType;

    public enum EncounterType {
        OPD,
        EMERGENCY,
        FOLLOW_UP
    }
}