package com.hospital.facility.entity;

import java.time.LocalDateTime;

public class BedAssignment {

    private Long assignmentId;
    private Long admissionId;
    private Long bedId;
    private LocalDateTime assignedAt;
    private LocalDateTime releasedAt;
}