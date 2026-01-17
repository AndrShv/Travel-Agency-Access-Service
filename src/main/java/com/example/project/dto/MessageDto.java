package com.example.project.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class MessageDto {
    private UUID id;
    @NotNull(message = "User ID is required")
    private UUID userId;
    private String subject;
    private String body;
    private LocalDateTime sentAt;
}
