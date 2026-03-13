package com.example.studnetattendance.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // public APIs
                        .requestMatchers("/api/auth/register").permitAll()

                        // ADMIN only
                        .requestMatchers("/students/add",
                                "/students/delete/**",
                                "/subjects/add")
                        .hasRole("ADMIN")

                        // USER + ADMIN
                        .requestMatchers("/students",
                                "/subjects",
                                "/attendance")
                        .hasAnyRole("ADMIN","USER")

                        .anyRequest().authenticated()
                )

                .formLogin(form -> form.permitAll())
                .logout(logout -> logout.permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}