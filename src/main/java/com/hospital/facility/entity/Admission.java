package com.hospital.facility.entity;

import java.time.LocalDateTime;

public class Admission {

    private Long admissionId;
    private Long patientId;
    private Long wardId;
    private Long admittingDoctorId;
    private LocalDateTime admissionDate;
    private String admissionReason;
    private AdmissionType admissionType;
    private AdmissionStatus status;

    public enum AdmissionType {
        PLANNED,
        EMERGENCY
    }

    public enum AdmissionStatus {
        ADMITTED,
        UNDER_TREATMENT,
        READY_FOR_DISCHARGE,
        DISCHARGED
    }
}