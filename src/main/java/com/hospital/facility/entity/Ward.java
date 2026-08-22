package com.hospital.facility.entity;

public class Ward {

    private Long wardId;
    private Long branchId;
    private String wardName;
    private WardType wardType;
    private Integer totalBeds;

    public enum WardType {
        GENERAL,
        ICU,
        PRIVATE,
        MATERNITY
    }
}