package com.example.SpringLearningProject.security;

import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Collection;
import java.util.List;

@Configuration
//@EnableWebSecurity
public class SecurityConfiguration {

    /*****
    When httpBasic() is enabled, Spring Security adds a BasicAuthenticationFilter to the security filter chain.
    The BasicAuthenticationFilter extracts the credentials from the Authorization header.
    It creates an UsernamePasswordAuthenticationToken and passes it to the AuthenticationManager for verification.
    If authentication is successful, the resulting Authentication object is placed into the SecurityContextHolder, allowing the request to proceed.
    If authentication fails, a 401 response is returned, triggering a login dialog in most browsers.
     ******/


    // user name is should be placed in the application properties file.
    // Password must be sent in spring run command.
    // Also, user credentials must be part of database here(we used data.sql to insert user credentials)
    // User Name: user , Password : ourpassword
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http.csrf(AbstractHttpConfigurer::disable)
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth.requestMatchers("/v1/**").authenticated().anyRequest().permitAll())
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Autowired
    private UserDetailsService userDetailsService;

    //user pre-defined authentication provider and make it use our implementation of UserDetailsService class
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return  daoAuthenticationProvider;
    }

}

/*
@Configuration
public class SecurityConfiguration {

    //Comment: user {bcrypt} before the encrypted password or create PasswordEncoder Bean.

    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails user = User.builder()
                .username("user")
                //.password("{noop}ourpassword") // plain password, {noop} indicates no encryption
                .password("{bcrypt}$2a$12$4leyAR.ClA1VZo.k7800NObq8ZRd5L13/5CeotFoHCZ1UH1BqClsa")
                .build();
        return new InMemoryUserDetailsManager(user);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
*/