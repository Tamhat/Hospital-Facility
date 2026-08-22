package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "beds")
public class Bed {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bedId;
    private Long wardId;
    @NotBlank(message = "bedNumber is required")
    @NotBlank(message = "bedNumber is required")
    private String bedNumber;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private BedStatus status;

    public enum BedStatus {
        VACANT,
        RESERVED,
        OCCUPIED,
        UNDER_CLEANING,
        OUT_OF_SERVICE
    }
}