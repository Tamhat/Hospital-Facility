package com.hospital.facility.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "notifications")
public class Notification {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;
    private Long userId;
    @NotBlank(message = "type is required")
    @NotBlank(message = "type is required")
    private String type;
    @NotBlank(message = "title is required")
    @NotBlank(message = "title is required")
    private String title;
    @NotBlank(message = "message is required")
    @NotBlank(message = "message is required")
    private String message;
    private Long referenceId;
    private Boolean isRead;
    private LocalDateTime createdAt;
}