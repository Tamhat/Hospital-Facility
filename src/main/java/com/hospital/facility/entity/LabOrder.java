package com.hospital.facility.entity;

import java.time.LocalDateTime;

public class LabOrder {

    private Long orderId;
    private Long encounterId;
    private Long admissionId;
    private Long patientId;
    private Long testId;
    private Long orderedBy;
    private LabPriority priority;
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