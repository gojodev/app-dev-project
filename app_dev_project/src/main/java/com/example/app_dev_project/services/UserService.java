package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.UserDTO;
import com.example.app_dev_project.entities.User;

public interface UserService {
    UserDTO findById(long id);
    User save(User user);
}
