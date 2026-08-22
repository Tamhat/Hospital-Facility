package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "lab_reports")
public class LabReport {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;
    private Long labOrderId;
    @NotBlank(message = "resultValues is required")
    @NotBlank(message = "resultValues is required")
    private String resultValues;
    private List<String> abnormalFlags;
    private Long interpretedBy;
    private String reportFileUrl;
    private LocalDateTime reportDate;
}