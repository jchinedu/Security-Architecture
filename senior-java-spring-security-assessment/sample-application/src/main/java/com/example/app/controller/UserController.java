package com.example.app.controller;

import com.example.app.dto.UserMeResponse;
import com.example.app.model.AppUser;
import com.example.app.service.AppUserDetailsService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final AppUserDetailsService userDetailsService;

    public UserController(AppUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @GetMapping("/me")
    public UserMeResponse me(Authentication authentication) {
        AppUser appUser = userDetailsService.loadDomainUserByUsername(authentication.getName());

        return new UserMeResponse(
                appUser.getId(),
                appUser.getUsername(),
                appUser.getRoles().stream().sorted().toList()
        );
    }
}
