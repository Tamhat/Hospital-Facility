package com.hospital.facility.entity;

import java.time.LocalDateTime;

public class Document {

    private Long documentId;
    private Long referenceId;
    private String referenceType;
    private DocumentType documentType;
    private String fileUrl;
    private LocalDateTime uploadedAt;

    public enum DocumentType {
        LAB_REPORT,
        CONSENT_FORM,
        ID_PROOF,
        DISCHARGE_SUMMARY
    }
}