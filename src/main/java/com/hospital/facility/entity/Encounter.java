package com.hospital.facility.entity;

import java.time.LocalDateTime;

public class Encounter {

    private Long encounterId;
    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private LocalDateTime encounterDate;
    private String chiefComplaint;
    private String clinicalNotes;
    private String vitalsSnapshot;
    private EncounterType encounterType;

    public enum EncounterType {
        OPD,
        EMERGENCY,
        FOLLOW_UP
    }
}