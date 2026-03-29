package com.example.app.service;

import com.example.app.dto.LoginRequest;
import com.example.app.dto.LoginResponse;
import com.example.app.model.AppUser;
import com.example.security.config.SecurityStarterProperties;
import com.example.security.jwt.JwtTokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AppUserDetailsService userDetailsService;
    private final JwtTokenService jwtTokenService;
    private final SecurityStarterProperties properties;

    public AuthService(
            AuthenticationManager authenticationManager,
            AppUserDetailsService userDetailsService,
            JwtTokenService jwtTokenService,
            SecurityStarterProperties properties
    ) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtTokenService = jwtTokenService;
        this.properties = properties;
    }

    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        AppUser appUser = userDetailsService.loadDomainUserByUsername(request.getUsername());
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtTokenService.generateToken(appUser.getId(), userDetails);

        return new LoginResponse(
                appUser.getId(),
                appUser.getUsername(),
                appUser.getRoles().stream().sorted().toList(),
                token,
                properties.getExpirationMillis()
        );
    }
}
