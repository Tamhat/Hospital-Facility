package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "appointments")
public class Appointment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private Long departmentId;
    private LocalDate appointmentDate;
    @NotBlank(message = "timeSlot is required")
    @NotBlank(message = "timeSlot is required")
    private String timeSlot;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private AppointmentType appointmentType;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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