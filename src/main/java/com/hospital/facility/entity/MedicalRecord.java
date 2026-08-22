package com.hospital.facility.entity;

import java.time.LocalDateTime;
import java.util.List;

public class MedicalRecord {

    private Long recordId;
    private Long patientId;
    private String bloodGroup;
    private List<String> allergies;
    private List<String> chronicConditions;
    private String familyHistory;
    private List<String> immunizationHistory;
    private LocalDateTime createdAt;
    private LocalDateTime lastUpdatedAt;
}