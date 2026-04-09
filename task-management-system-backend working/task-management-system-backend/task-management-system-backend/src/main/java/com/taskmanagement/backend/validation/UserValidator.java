package com.taskmanagement.backend.validation;

import com.taskmanagement.backend.dto.LoginRequestDto;
import com.taskmanagement.backend.exception.ValidationException;
import org.springframework.stereotype.Component;

@Component
public class UserValidator {

    public void validateLogin(LoginRequestDto dto) {

        if (dto.getEmail() == null || dto.getEmail().trim().isEmpty()) {
            throw new ValidationException("Email must not be empty");
        }

        if (!dto.getEmail().contains("@")) {
            throw new ValidationException("Invalid email format");
        }

        if (dto.getPassword() == null || dto.getPassword().trim().isEmpty()) {
            throw new ValidationException("Password must not be empty");
        }

        if (dto.getPassword().length() < 4) {
            throw new ValidationException("Password must be at least 4 characters long");
        }
    }
}