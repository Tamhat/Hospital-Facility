package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "departments")
public class Department {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentId;
    private Long branchId;
    @NotBlank(message = "departmentName is required")
    @NotBlank(message = "departmentName is required")
    private String departmentName;
    private Long headDoctorId;
    @NotBlank(message = "operatingHours is required")
    @NotBlank(message = "operatingHours is required")
    private String operatingHours;
}