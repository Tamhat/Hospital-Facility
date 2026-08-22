package com.hospital.facility.entity;

import java.time.LocalDate;

public class Diagnosis {

    private Long diagnosisId;
    private Long encounterId;
    private String diagnosisCode;
    private String diagnosisName;
    private String severity;
    private LocalDate diagnosedDate;
}