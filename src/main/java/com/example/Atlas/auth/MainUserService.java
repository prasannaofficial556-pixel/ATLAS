package com.example.Atlas.auth;


import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

@Service
public class MainUserService implements UserDetailsService {


    private final MainUserRepository mainUserRepository;

    public MainUserService(MainUserRepository mainUserRepository) {
        this.mainUserRepository = mainUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        MainUserEntity user = mainUserRepository.findByusername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return User.withUsername(user.getUsername())
                .password(user.getPassword()) // must be BCrypt hashed
                .roles("USER") // or fetch from user.getRoles() if you have roles stored
                .build();
    }
}
