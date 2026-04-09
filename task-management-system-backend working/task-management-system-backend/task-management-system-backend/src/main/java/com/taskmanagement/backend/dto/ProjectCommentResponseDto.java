package com.taskmanagement.backend.dto;

import java.time.LocalDateTime;

public class ProjectCommentResponseDto {

    private Long id;
    private String message;
    private Long projectId;
    private Long userId;
    private LocalDateTime createdAt;

    public ProjectCommentResponseDto(Long id,
                                     String message,
                                     Long projectId,
                                     Long userId,
                                     LocalDateTime createdAt) {
        this.id = id;
        this.message = message;
        this.projectId = projectId;
        this.userId = userId;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public Long getProjectId() {
        return projectId;
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}