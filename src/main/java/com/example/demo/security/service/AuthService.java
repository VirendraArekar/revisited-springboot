package com.example.demo.security.service;

import com.example.demo.security.dto.AuthResponse;
import com.example.demo.security.dto.LoginRequest;
import com.example.demo.security.dto.RegisterRequest;
import com.example.demo.security.entity.Role;
import com.example.demo.security.entity.User;
import com.example.demo.security.repository.SecurityUserRepository;
import com.example.demo.security.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service("securityAuthService")
public class AuthService {

    private final SecurityUserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final UserDetailsService userDetailsService;

    private final JwtService jwtService;

    public AuthService(
        SecurityUserRepository userRepository,
        PasswordEncoder passwordEncoder,
        AuthenticationManager authenticationManager,
        UserDetailsService userDetailsService,
        JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

    // Register user

    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {

            throw new IllegalArgumentException(
                "Email already registered"
            );
        }

        User user = new User(
            request.getEmail(),
            passwordEncoder.encode(request.getPassword()),
            Role.USER
        );

        userRepository.save(user);

        UserDetails userDetails =
            userDetailsService.loadUserByUsername(
                user.getEmail()
            );

        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(
            token,
            jwtService.getExpiration()
        );
    }

    // Login user

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
            )
        );

        UserDetails userDetails =
            userDetailsService.loadUserByUsername(
                request.getEmail()
            );

        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(
            token,
            jwtService.getExpiration()
        );
    }
}
