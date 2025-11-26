package com.example.app_dev_project.controller;

import com.example.app_dev_project.entities.User;
import com.example.app_dev_project.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/debug")
@AllArgsConstructor
public class VerifyController {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    @GetMapping("/test-password")
    public Map<String, Object> testPassword(@RequestParam String username, @RequestParam String password) {
        Map<String, Object> result = new HashMap<>();

        User user = userRepository.findByUsername(username).orElse(null);

        if (user == null) {
            result.put("error", "User not found");
            result.put("username", username);
            return result;
        }

        result.put("username", user.getUsername());
        result.put("storedHash", user.getPassword());
        result.put("enteredPassword", password);
        result.put("hashStartsWith", user.getPassword().substring(0, Math.min(10, user.getPassword().length())));
        result.put("passwordMatches", passwordEncoder.matches(password, user.getPassword()));
        result.put("role", user.getRole());
        result.put("enabled", user.isEnabled());

        return result;
    }

    @GetMapping("/all-users")
    public Object getAllUsers() {
        return userRepository.findAll();
    }
}

