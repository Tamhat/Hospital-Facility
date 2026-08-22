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
@Table(name = "lab_tests")
public class LabTest {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long testId;
    @NotBlank(message = "testName is required")
    @NotBlank(message = "testName is required")
    private String testName;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private TestCategory testCategory;
    @PositiveOrZero(message = "price must be positive or zero")
    private BigDecimal price;
    @NotBlank(message = "normalRange is required")
    @NotBlank(message = "normalRange is required")
    private String normalRange;

    public enum TestCategory {
        BLOOD,
        IMAGING,
        PATHOLOGY
    }
}