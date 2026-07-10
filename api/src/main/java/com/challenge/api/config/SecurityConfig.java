package com.challenge.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    // Security filter pipeline that each request must go through.
    // Checks authorization for endpoints access will return a 403 error if role is missing.
    // Uses https basic authentication to see if user is authenticated
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.securityMatcher("/api/**")
                .authorizeHttpRequests(auth -> auth.anyRequest().hasRole("API"))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(csrf -> csrf.disable())
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }
    // Determines who will be able to log into each account. Each person must enter a username and passwrod to log in.
    // If no credentials are given a 401 error will be thrown noting that the user is unauthorized
    // To get role based authorization 403 error chnage the role to GUEST(Or anything) and this will make it throw a 403
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails webhookUser = User.builder()
                .username("employees-r-us")
                .password(encoder.encode("password"))
                .roles("API")
                .build();
        return new InMemoryUserDetailsManager(webhookUser);
    }

    // Hashes plaintext password and adds a salt to it. Makes passwords hard to brute force
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
