package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "vital_signss")
public class VitalSigns {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long chartId;
    private Long admissionId;
    private Long recordedBy;
    @NotBlank(message = "bloodPressure is required")
    @NotBlank(message = "bloodPressure is required")
    private String bloodPressure;
    private BigDecimal temperature;
    private Integer pulse;
    private BigDecimal spO2;
    private LocalDateTime recordedAt;
    private String notes;
}