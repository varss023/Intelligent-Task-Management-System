package com.taskmanagement.backend.controller;

import com.taskmanagement.backend.dto.TaskRequestDto;
import com.taskmanagement.backend.model.Task;
import com.taskmanagement.backend.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/{projectId}")
    public Task createTask(
            @PathVariable Long projectId,
            @Valid @RequestBody TaskRequestDto dto) {
        return taskService.createTask(projectId, dto);
    }

    @GetMapping("/{projectId}")
    public List<Task> getTasks(@PathVariable Long projectId) {
        return taskService.getTasksByProject(projectId);
    }

    @PutMapping("/{taskId}/status")
    public Task updateTaskStatus(
            @PathVariable Long taskId,
            @RequestParam String status) {
        return taskService.updateTaskStatus(taskId, status);
    }

    @DeleteMapping("/{taskId}")
    public String deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return "Task deleted successfully";
    }
}