package com.taskmanagement.backend.service;

import com.taskmanagement.backend.dto.TaskRequestDto;
import com.taskmanagement.backend.exception.*;
import com.taskmanagement.backend.model.Project;
import com.taskmanagement.backend.model.Task;
import com.taskmanagement.backend.repository.ProjectRepository;
import com.taskmanagement.backend.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final AuthService authService;

    public TaskService(TaskRepository taskRepository,
                       ProjectRepository projectRepository,
                       AuthService authService) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.authService = authService;
    }

    public Task createTask(Long projectId, TaskRequestDto dto) {

        Long userId = authService.getLoggedInUserId();

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getOwner().getId().equals(userId)) {
            throw new UnauthorizedException("Access denied");
        }

        if (!List.of("TODO", "IN_PROGRESS", "DONE").contains(dto.getStatus())) {
            throw new InvalidOperationException("Invalid task status");
        }

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setStatus(dto.getStatus());
        task.setDueDate(dto.getDueDate());
        task.setProject(project);

        return taskRepository.save(task);
    }

    public List<Task> getTasksByProject(Long projectId) {

        Long userId = authService.getLoggedInUserId();

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getOwner().getId().equals(userId)) {
            throw new UnauthorizedException("Access denied");
        }

        return taskRepository.findByProjectId(projectId);
    }

    public Task updateTaskStatus(Long taskId, String status) {

        if (!List.of("TODO", "IN_PROGRESS", "DONE").contains(status)) {
            throw new InvalidOperationException("Invalid status");
        }

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        task.setStatus(status);
        return taskRepository.save(task);
    }

    public void deleteTask(Long taskId) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        taskRepository.delete(task);
    }
}