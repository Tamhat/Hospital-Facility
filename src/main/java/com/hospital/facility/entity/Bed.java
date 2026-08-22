package com.hospital.facility.entity;

public class Bed {

    private Long bedId;
    private Long wardId;
    private String bedNumber;
    private BedStatus status;

    public enum BedStatus {
        VACANT,
        RESERVED,
        OCCUPIED,
        UNDER_CLEANING,
        OUT_OF_SERVICE
    }
}