package com.taskmanagement.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProjectRequestDto {

    @NotBlank(message = "Project name is required")
    @Size(min = 3, message = "Project name must be at least 3 characters")
    private String name;

    @NotBlank(message = "Project description is required")
    @Size(min = 5, message = "Project description must be at least 5 characters")
    private String description;

    public ProjectRequestDto() {
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}