package com.hospital.facility.entity;

import java.time.LocalDate;
import java.util.List;

public class Prescription {

    private Long prescriptionId;
    private Long encounterId;
    private Long patientId;
    private Long doctorId;
    private List<MedicineItem> medicines;
    private String instructions;
    private LocalDate prescribedDate;
    private PrescriptionStatus status;

    public enum PrescriptionStatus {
        ACTIVE,
        DISPENSED,
        EXPIRED
    }

    public class MedicineItem {
        private Long medicineId;
        private String dosage;
        private String frequency;
        private String duration;
    }
}