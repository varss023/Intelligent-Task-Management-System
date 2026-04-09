package com.taskmanagement.backend.validation;

import com.taskmanagement.backend.dto.ProjectRequestDto;
import com.taskmanagement.backend.exception.ValidationException;
import org.springframework.stereotype.Component;

@Component
public class ProjectValidator {

    public void validateCreateProject(ProjectRequestDto dto) {

        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new ValidationException("Project name must not be empty");
        }

        if (dto.getName().length() < 3) {
            throw new ValidationException("Project name must be at least 3 characters long");
        }


    }
}