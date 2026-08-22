package com.hospital.facility.entity;

import java.time.LocalDateTime;
import java.util.List;

public class LabReport {

    private Long reportId;
    private Long labOrderId;
    private String resultValues;
    private List<String> abnormalFlags;
    private Long interpretedBy;
    private String reportFileUrl;
    private LocalDateTime reportDate;
}