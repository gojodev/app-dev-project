package com.example.app_dev_project.security;

import com.example.app_dev_project.services.LoadUserDetailsServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)  //!
@AllArgsConstructor
public class SecurityConfig {

    private LoadUserDetailsServiceImpl userDetailsService;

    @Bean
    BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        // Public endpoints
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html", "/swagger-resources/**", "/webjars/**", "/h2-console/**", "/actuator/**").permitAll()

                        // Role-based URL security
                        .requestMatchers("GET", "/api/planets/**", "/api/moons/**").hasAnyRole("STUDENT", "STAFF", "ADMIN")

                        // STAFF: Can create, update, delete planets and moons
                        .requestMatchers("POST", "/api/planets/**", "/api/moons/**").hasAnyRole("STAFF", "ADMIN")
                        .requestMatchers("PATCH", "/api/planets/**", "/api/moons/**").hasAnyRole("STAFF", "ADMIN")
                        .requestMatchers("PUT", "/api/planets/**", "/api/moons/**").hasAnyRole("STAFF", "ADMIN")
                        .requestMatchers("DELETE", "/api/planets/**", "/api/moons/**").hasAnyRole("STAFF", "ADMIN")

                        // ADMIN: Full access
                        .requestMatchers("/api/users/**", "/graphql/**", "/verify/**").hasRole("ADMIN")

                        // All other requests require authentication
                        .anyRequest().authenticated()
                )
                .httpBasic(basic -> {}) // Enable HTTP Basic Authentication
                .formLogin(form -> form
                        .permitAll()
                        .defaultSuccessUrl("/swagger-ui/index.html", true)
                )
                .logout(LogoutConfigurer::permitAll)
                .userDetailsService(userDetailsService)
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable)); // Allow H2 console frames

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

