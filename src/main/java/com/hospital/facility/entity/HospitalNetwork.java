package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "hospital_networks")
public class HospitalNetwork {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long networkId;
    @NotBlank(message = "networkName is required")
    @NotBlank(message = "networkName is required")
    private String networkName;
    @NotBlank(message = "ownerOrganization is required")
    @NotBlank(message = "ownerOrganization is required")
    private String ownerOrganization;
    @NotBlank(message = "headquarterLocation is required")
    @NotBlank(message = "headquarterLocation is required")
    private String headquarterLocation;
    private Integer totalBranches;
    @NotBlank(message = "accreditationDetails is required")
    @NotBlank(message = "accreditationDetails is required")
    private String accreditationDetails;
}