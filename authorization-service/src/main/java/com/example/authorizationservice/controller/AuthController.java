package com.example.authorizationservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private UserDetailsService userDetailsService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @PostMapping("/validate")
    public Boolean validateUser(@RequestParam String username, 
                               @RequestParam String password,
                               @RequestParam String role) {
        try {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            boolean passwordMatches = passwordEncoder.matches(password, userDetails.getPassword());
            boolean roleMatches = userDetails.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_" + role));
                
            return passwordMatches && roleMatches;
        } catch (Exception e) {
            return false;
        }
    }
    
    @GetMapping("/health")
    public String health() {
        return "Authorization Service is UP";
    }
}