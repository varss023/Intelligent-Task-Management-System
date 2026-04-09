package com.taskmanagement.backend.service;

import com.taskmanagement.backend.dto.LoginRequestDto;
import com.taskmanagement.backend.dto.RegisterDto;
import com.taskmanagement.backend.exception.*;
import com.taskmanagement.backend.model.User;
import com.taskmanagement.backend.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final HttpSession session;

    public AuthService(UserRepository userRepository, HttpSession session) {
        this.userRepository = userRepository;
        this.session = session;
    }

    public void register(RegisterDto dto) {

        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new DuplicateEntryException("Email already exists");
        }

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        userRepository.save(user);
    }


    public String login(LoginRequestDto dto) {

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new UnauthorizedException("Invalid credentials");
        }

        session.setAttribute("LOGGED_IN_USER_ID", user.getId());
        return "Login successful";
    }

    public Long getLoggedInUserId() {

        Object userId = session.getAttribute("LOGGED_IN_USER_ID");
        if (userId == null) {
            throw new UnauthorizedException("Please login");
        }
        return (Long) userId;
    }

    public void logout() {
        session.invalidate();
    }
}