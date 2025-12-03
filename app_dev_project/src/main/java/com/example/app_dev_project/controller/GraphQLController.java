package com.example.app_dev_project.controller;

import com.example.app_dev_project.dtos.Mappers;
import com.example.app_dev_project.dtos.UserDTO;
import com.example.app_dev_project.entities.User;
import com.example.app_dev_project.exceptions.NotFoundException;
import com.example.app_dev_project.repositories.UserRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;

@Controller
@AllArgsConstructor
public class GraphQLController {
    BCryptPasswordEncoder bCryptPasswordEncoder;

    public final UserRepository userRepository;
    // You said I could use this instead of a dedicated class (time)

    @QueryMapping
    UserDTO findUserById(@Argument int id){
        return userRepository.findById((long) id)
                .map(Mappers::mapUserToUserDTO).
                orElseThrow(() -> new NotFoundException("User was not found"));
    }

    @MutationMapping
    UserDTO saveUser(@Valid @Argument("user") UserDTO userDTO){
        User user = Mappers.mapUserDtoToUser(userDTO);
        user.setPassword(bCryptPasswordEncoder.encode(userDTO.password()));
        user = userRepository.save(user);
        return Mappers.mapUserToUserDTO(user);
    }


}
