package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "medicines")
public class Medicine {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long medicineId;
    @NotBlank(message = "drugName is required")
    @NotBlank(message = "drugName is required")
    private String drugName;
    @NotBlank(message = "genericName is required")
    @NotBlank(message = "genericName is required")
    private String genericName;
    @NotBlank(message = "manufacturer is required")
    @NotBlank(message = "manufacturer is required")
    private String manufacturer;
    @NotBlank(message = "category is required")
    @NotBlank(message = "category is required")
    private String category;
    private Boolean isControlledSubstance;
}