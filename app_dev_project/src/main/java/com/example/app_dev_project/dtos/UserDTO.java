package com.example.app_dev_project.dtos;

public record UserDTO (
        String username,
        String password,
        String role,
        boolean enabled
){
}
