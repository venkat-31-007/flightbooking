package com.ey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.Repository.UserRepository;
import com.ey.dto.AuthRequest;
import com.ey.dto.AuthResponse;
import com.ey.dto.RegisterRequest;
import com.ey.entity.User;
import com.ey.enums.Role;
import com.ey.security.JwtUtil;

@RestController

@RequestMapping("/api/auth")

public class AuthController {
 
    @Autowired

    private AuthenticationManager authenticationManager;
 
    @Autowired

    private UserRepository userRepository;
 
    @Autowired

    private PasswordEncoder passwordEncoder;
 
    @Autowired

    private JwtUtil jwtUtil;
 
    @PostMapping("/register")

    public String register(@RequestBody RegisterRequest request) {

        User user = new User();

        user.setUsername(request.getUsername());

        user.setEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(request.getRole() != null ? request.getRole() : Role.USER);
 
        userRepository.save(user);

        return "User registered successfully!";

    }
 
    @PostMapping("/login")

    public AuthResponse login(@RequestBody AuthRequest request) {

        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())

        );
 
        User user = userRepository.findByEmail(request.getEmail())

                .orElseThrow(() -> new RuntimeException("User not found"));
 
        GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + user.getRole().name());
 
        String token = jwtUtil.generateToken(

                new org.springframework.security.core.userdetails.User(

                        user.getEmail(),

                        user.getPassword(),

                        List.of(authority)

                )

        );
 
        return new AuthResponse(token);

    }

}

 