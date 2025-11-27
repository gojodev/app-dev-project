package com.example.app_dev_project.controller;
import com.example.app_dev_project.entities.User;
import com.example.app_dev_project.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
@Controller
public class UserGraphQLController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @QueryMapping
    @PreAuthorize("hasRole('ADMIN')")
    public User findUserById(@Argument Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }
    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public User createUser(@Argument String username, @Argument String password, @Argument String role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        user.setEnabled(true);
        return userRepository.save(user);
    }
}