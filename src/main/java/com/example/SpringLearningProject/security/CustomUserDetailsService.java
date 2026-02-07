package com.example.SpringLearningProject.security;

import com.example.SpringLearningProject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

//TODO:
// Database Authentication: For production applications, implement a custom UserDetailsService to retrieve user details (username, password, roles) from a database (e.g., using Spring Data JPA) instead of in-memory storage.
//JWT (JSON Web Tokens): For stateless REST APIs, configure Spring Security to use JWT for authentication and authorization. This involves creating utility classes for token generation/validation and adding a custom filter to the security chain to process JWT tokens in incoming requests.
//OAuth2: Spring Security also provides extensive support for OAuth2 and OIDC for third-party authentication (e.g., Google, GitHub, Okta).
//CSRF Protection: Spring Security provides default protection against Cross-Site Request Forgery (CSRF) attacks for stateful web applications. It can be disabled for stateless APIs if necessary.

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User Not Found Exception"));
    }
}


/*
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        LogMgr.log(LogMgr.springLog, "Sadasiva : loadUserByUsername", UUID.randomUUID().toString());
        PasswordEncoder encoder =
                PasswordEncoderFactories.createDelegatingPasswordEncoder();

        return User.builder()
                .username("user")
                .password(encoder.encode("ourpassword"))
                //.password("{bcrypt}$2a$12$4leyAR.ClA1VZo.k7800NObq8ZRd5L13/5CeotFoHCZ1UH1BqClsa")
                .build();
    }
    */