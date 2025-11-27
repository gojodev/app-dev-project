package com.example.app_dev_project.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface LoadUserDetailsService {

    UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;
}
