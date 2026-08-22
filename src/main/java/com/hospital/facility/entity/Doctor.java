package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "doctors")
public class Doctor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorId;
    @NotBlank(message = "name is required")
    @NotBlank(message = "name is required")
    private String name;
    @NotBlank(message = "specialization is required")
    @NotBlank(message = "specialization is required")
    private String specialization;
    @NotBlank(message = "qualification is required")
    @NotBlank(message = "qualification is required")
    private String qualification;
    @NotBlank(message = "licenseNumber is required")
    @NotBlank(message = "licenseNumber is required")
    private String licenseNumber;
    private Long departmentId;
    private BigDecimal consultationFee;
    @NotBlank(message = "availabilitySchedule is required")
    @NotBlank(message = "availabilitySchedule is required")
    private String availabilitySchedule;
}