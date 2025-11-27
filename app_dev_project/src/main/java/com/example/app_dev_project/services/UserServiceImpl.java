package com.example.app_dev_project.services;

import com.example.app_dev_project.dtos.Mappers;
import com.example.app_dev_project.dtos.UserDTO;
import com.example.app_dev_project.entities.User;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;

    @Override
    public UserDTO findById(long id) {
        return userRepository
                .findById(id)
                .map(Mappers::mapUserToUserDTO)
                .orElseThrow(()-> new NotFoundException("User not found"));
    }

    @Override
    public User save(User user) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        user.setId(null);
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
}
