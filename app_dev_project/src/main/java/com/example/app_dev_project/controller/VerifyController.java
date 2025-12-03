package com.example.app_dev_project.controller;

import com.example.app_dev_project.entities.User;
import com.example.app_dev_project.repositories.UserRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/verify")
@AllArgsConstructor
@Validated
public class VerifyController { //do we need this?

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/test-password")
    public Map<String, Object> testPassword(
            @RequestParam @NotBlank @Size(min = 3, max = 50) String username,
            @RequestParam @NotBlank @Size(min = 8, max = 100) String password) {
        Map<String, Object> result = new HashMap<>();

        User user = userRepository.findByUsername(username).orElse(null);

        if (user == null) {
            result.put("error", "User not found");
            result.put("username", username);
            return result;
        }

        result.put("username", user.getUsername());
        result.put("passwordMatches", passwordEncoder.matches(password, user.getPassword()));
        result.put("role", user.getRole());
        result.put("enabled", user.isEnabled());

        return result;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all-users")
    public Object getAllUsers() {
        return userRepository.findAll();
    }
}

