package com.taskmanagement.backend.service;

import com.taskmanagement.backend.dto.ProjectRequestDto;
import com.taskmanagement.backend.exception.ResourceNotFoundException;
import com.taskmanagement.backend.model.Project;
import com.taskmanagement.backend.model.User;
import com.taskmanagement.backend.repository.ProjectRepository;
import com.taskmanagement.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final AuthService authService;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository,
                          AuthService authService,
                          UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.authService = authService;
        this.userRepository = userRepository;
    }

    public Project createProject(ProjectRequestDto dto) {

        Long userId = authService.getLoggedInUserId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Project project = new Project();
        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        project.setOwner(user);

        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {

        Long userId = authService.getLoggedInUserId();
        return projectRepository.findByOwnerId(userId);
    }

    public void deleteProject(Long projectId) {

        Long userId = authService.getLoggedInUserId();

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getOwner().getId().equals(userId)) {
            throw new ResourceNotFoundException("Unauthorized access");
        }

        projectRepository.delete(project);
    }
}