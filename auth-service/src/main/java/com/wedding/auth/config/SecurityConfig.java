package com.wedding.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // For Postman testing of REST APIs
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/temp/**").permitAll()   // allow your temp endpoint
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults()); // keep basic auth for other endpoints (optional)

        return http.build();
    }
}
