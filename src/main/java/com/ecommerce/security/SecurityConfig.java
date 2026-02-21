package com.ecommerce.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            // ⭐ VERY IMPORTANT FOR JWT
            .sessionManagement(session ->
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .authorizeHttpRequests(auth -> auth

                // 🔓 Public APIs
                .requestMatchers(
                        "/swagger-ui/**",
                        "/v3/api-docs/**",
                        "/api/v1/auth/**"
                ).permitAll()

                // 👤 USER + ADMIN
                .requestMatchers(HttpMethod.GET,"/api/v1/products/**")
                .hasAnyRole("USER","ADMIN")

                // 👑 ADMIN ONLY
                .requestMatchers(HttpMethod.POST,"/api/v1/products/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT,"/api/v1/products/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE,"/api/v1/products/**").hasRole("ADMIN")

                .anyRequest().authenticated()
            );

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}