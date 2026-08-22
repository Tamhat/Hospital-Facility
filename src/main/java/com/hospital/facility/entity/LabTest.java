package com.hospital.facility.entity;

import java.math.BigDecimal;

public class LabTest {

    private Long testId;
    private String testName;
    private TestCategory testCategory;
    private BigDecimal price;
    private String normalRange;

    public enum TestCategory {
        BLOOD,
        IMAGING,
        PATHOLOGY
    }
}