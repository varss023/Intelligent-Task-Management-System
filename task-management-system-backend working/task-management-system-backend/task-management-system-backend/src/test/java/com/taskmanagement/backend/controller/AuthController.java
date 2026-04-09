package com.taskmanagement.backend.controller;

import com.taskmanagement.backend.model.User;
import com.taskmanagement.backend.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("User already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);
        return ResponseEntity.ok("Registered successfully");
    }

    // ✅ LOGIN (FIXED FOR EXISTING USERS)
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User request,
                                        HttpServletRequest httpRequest) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        /*
         ✅ VERY IMPORTANT:
         Invalidate any existing session to avoid stale-session bugs
        */
        HttpSession oldSession = httpRequest.getSession(false);
        if (oldSession != null) {
            oldSession.invalidate();
        }

        // ✅ Create a fresh session
        HttpSession newSession = httpRequest.getSession(true);
        newSession.setAttribute("USER_ID", user.getId());
        newSession.setMaxInactiveInterval(30 * 60); // 30 minutes

        return ResponseEntity.ok("Login successful");
    }

    // ✅ LOGOUT (MANDATORY FIX)
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpSession session) {
        if (session != null) {
            session.invalidate(); // 🔥 THIS IS THE KEY
        }
        return ResponseEntity.ok("Logged out successfully");
    }
}