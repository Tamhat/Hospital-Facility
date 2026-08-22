package com.hospital.facility.entity;

public class Branch {

    private Long branchId;
    private Long networkId;
    private String branchName;
    private String address;
    private String city;
    private BranchType branchType;
    private Integer totalBeds;
    private String licenseNumber;
    private BranchStatus status;

    public enum BranchType {
        GENERAL,
        SPECIALTY,
        EMERGENCY
    }

    public enum BranchStatus {
        ACTIVE,
        UNDER_MAINTENANCE,
        CLOSED
    }
}