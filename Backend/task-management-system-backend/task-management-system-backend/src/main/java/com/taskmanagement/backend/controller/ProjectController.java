package com.taskmanagement.backend.controller;

import com.taskmanagement.backend.dto.ProjectRequestDto;
import com.taskmanagement.backend.model.Project;
import com.taskmanagement.backend.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public Project createProject(@Valid @RequestBody ProjectRequestDto dto) {
        return projectService.createProject(dto);
    }

    @GetMapping
    public List<Project> getMyProjects() {
        return projectService.getAllProjects();
    }

    @DeleteMapping("/{projectId}")
    public String deleteProject(@PathVariable Long projectId) {
        projectService.deleteProject(projectId);
        return "Project deleted successfully";
    }
}