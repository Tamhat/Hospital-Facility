package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "patients")
public class Patient {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patientId;
    @NotBlank(message = "name is required")
    @NotBlank(message = "name is required")
    private String name;
    private LocalDate dateOfBirth;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private Gender gender;
    @NotBlank(message = "bloodGroup is required")
    @NotBlank(message = "bloodGroup is required")
    private String bloodGroup;
    @NotBlank(message = "emergencyContact is required")
    @NotBlank(message = "emergencyContact is required")
    private String emergencyContact;
    private List<String> allergies;
    private List<String> chronicConditions;
    private LocalDateTime registeredAt;

    public enum Gender {
        MALE,
        FEMALE,
        OTHER
    }
}