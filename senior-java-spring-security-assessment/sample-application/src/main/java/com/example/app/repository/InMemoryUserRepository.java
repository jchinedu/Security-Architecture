package com.example.app.repository;

import com.example.app.model.AppUser;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserRepository {

    private final PasswordEncoder passwordEncoder;
    private final Map<String, AppUser> users = new ConcurrentHashMap<>();

    public InMemoryUserRepository(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        users.put("user", new AppUser(
                1L,
                "user",
                passwordEncoder.encode("password"),
                Set.of("ROLE_USER")
        ));

        users.put("admin", new AppUser(
                2L,
                "admin",
                passwordEncoder.encode("password"),
                Set.of("ROLE_ADMIN", "ROLE_USER")
        ));
    }

    public Optional<AppUser> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }

    public Map<String, AppUser> findAll() {
        return users;
    }
}
