package com.hospital.facility.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Appointment {

    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private Long departmentId;
    private LocalDate appointmentDate;
    private String timeSlot;
    private AppointmentType appointmentType;
    private AppointmentStatus status;
    private LocalDateTime createdAt;

    public enum AppointmentType {
        NEW_CONSULTATION,
        FOLLOW_UP,
        EMERGENCY
    }

    public enum AppointmentStatus {
        SCHEDULED,
        CHECKED_IN,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED,
        NO_SHOW
    }
}
