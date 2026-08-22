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
@Table(name = "lab_orders")
public class LabOrder {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    @Min(value = 0, message = "encounterId cannot be negative")
    private Long encounterId;
    private Long admissionId;
    private Long patientId;
    private Long testId;
    private Long orderedBy;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private LabPriority priority;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private LabOrderStatus status;
    private LocalDateTime orderedAt;

    public enum LabPriority {
        ROUTINE,
        URGENT,
        STAT
    }

    public enum LabOrderStatus {
        ORDERED,
        SAMPLE_COLLECTED,
        IN_PROGRESS,
        REPORT_READY,
        CANCELLED
    }
}