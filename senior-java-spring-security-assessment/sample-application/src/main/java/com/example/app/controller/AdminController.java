package com.example.app.controller;

import com.example.app.repository.InMemoryUserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.TreeSet;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final InMemoryUserRepository userRepository;

    public AdminController(InMemoryUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users")
    public Map<String, Object> users() {
        return Map.of(
                "count", userRepository.findAll().size(),
                "users", new TreeSet<>(userRepository.findAll().keySet())
        );
    }
}
