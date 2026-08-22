package com.hospital.facility.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class VitalSigns {

    private Long chartId;
    private Long admissionId;
    private Long recordedBy;
    private String bloodPressure;
    private BigDecimal temperature;
    private Integer pulse;
    private BigDecimal spO2;
    private LocalDateTime recordedAt;
    private String notes;
}