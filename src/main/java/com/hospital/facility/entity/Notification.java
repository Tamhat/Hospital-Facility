package com.hospital.facility.entity;

import java.time.LocalDateTime;

public class Notification {

    private Long notificationId;
    private Long userId;
    private String type;
    private String title;
    private String message;
    private Long referenceId;
    private Boolean isRead;
    private LocalDateTime createdAt;
}
