package com.taskmanagement.backend.dto;

public class ProjectResponseDto {

    private Long id;
    private String name;
    private String description;

    public ProjectResponseDto(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
