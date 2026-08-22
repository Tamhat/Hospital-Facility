package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "wards")
public class Ward {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long wardId;
    private Long branchId;
    @NotBlank(message = "wardName is required")
    @NotBlank(message = "wardName is required")
    private String wardName;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private WardType wardType;
    private Integer totalBeds;

    public enum WardType {
        GENERAL,
        ICU,
        PRIVATE,
        MATERNITY
    }
}