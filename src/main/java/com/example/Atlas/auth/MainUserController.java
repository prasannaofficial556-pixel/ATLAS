package com.example.Atlas.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class MainUserController {

    private final MainUserRepository mainUserRepository;
    private final PasswordEncoder passwordEncoder;

    public MainUserController(MainUserRepository mainUserRepository, PasswordEncoder passwordEncoder) {
        this.mainUserRepository = mainUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public String register(@RequestBody MainUserEntity newUser) {
        if (mainUserRepository.findByusername(newUser.getUsername()).isPresent()) {
            return "Username already taken!";
        }

        newUser.setPassword(passwordEncoder.encode(newUser.getPassword())); // hash password
        newUser.setRoles(java.util.List.of("USER")); // default role
        mainUserRepository.save(newUser);

        return "User registered successfully!";
    }
}
