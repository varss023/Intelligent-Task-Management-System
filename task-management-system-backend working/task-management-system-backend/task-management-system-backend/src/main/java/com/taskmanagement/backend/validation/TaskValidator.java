package com.taskmanagement.backend.validation;

import com.taskmanagement.backend.dto.TaskRequestDto;
import com.taskmanagement.backend.exception.ValidationException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class TaskValidator {

    private static final List<String> VALID_STATUSES =
            List.of("TODO", "IN_PROGRESS", "DONE");

    public void validateCreateTask(TaskRequestDto dto) {

        if (dto.getTitle() == null || dto.getTitle().trim().isEmpty()) {
            throw new ValidationException("Task title must not be empty");
        }

        if (dto.getTitle().length() < 3) {
            throw new ValidationException("Task title must be at least 3 characters long");
        }

        if (dto.getStatus() == null ||
                !VALID_STATUSES.contains(dto.getStatus().toUpperCase())) {
            throw new ValidationException(
                    "Invalid task status. Allowed: TODO, IN_PROGRESS, DONE");
        }

        if (dto.getDueDate() != null &&
                dto.getDueDate().isBefore(LocalDate.now())) {
            throw new ValidationException("Due date cannot be in the past");
        }
    }

    public void validateStatusUpdate(String status) {

        if (status == null ||
                !VALID_STATUSES.contains(status.toUpperCase())) {
            throw new ValidationException(
                    "Invalid task status update");
        }
    }
}