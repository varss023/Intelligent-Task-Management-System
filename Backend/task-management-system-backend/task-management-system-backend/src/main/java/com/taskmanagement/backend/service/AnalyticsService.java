package com.taskmanagement.backend.service;

import com.taskmanagement.backend.model.Task;
import com.taskmanagement.backend.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {

    private final TaskRepository taskRepository;

    public AnalyticsService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Map<String, Object> getProjectAnalytics(Long projectId) {

        List<Task> tasks = taskRepository.findByProjectId(projectId);

        long totalTasks = tasks.size();
        long completedTasks = tasks.stream()
                .filter(t -> "DONE".equalsIgnoreCase(t.getStatus()))
                .count();

        long overdueTasks = tasks.stream()
                .filter(t -> t.getDueDate() != null)
                .filter(t -> t.getDueDate().isBefore(LocalDate.now()))
                .filter(t -> !"DONE".equalsIgnoreCase(t.getStatus()))
                .count();

        double progress = totalTasks == 0 ? 0
                : (completedTasks * 100.0) / totalTasks;

        Map<String, Object> map = new HashMap<>();
        map.put("totalTasks", totalTasks);
        map.put("completedTasks", completedTasks);
        map.put("overdueTasks", overdueTasks);
        map.put("progressPercentage", progress);

        return map;
    }
}