package com.hospital.facility.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Patient {

    private Long patientId;
    private String name;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String bloodGroup;
    private String emergencyContact;
    private List<String> allergies;
    private List<String> chronicConditions;
    private LocalDateTime registeredAt;

    public enum Gender {
        MALE,
        FEMALE,
        OTHER
    }
}
