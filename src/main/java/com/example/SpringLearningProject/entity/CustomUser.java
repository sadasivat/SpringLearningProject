package com.example.SpringLearningProject.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

// Comment : @Embeddable on class annotation is used to make muliple columns as primary key
// @EmbeddedId is used to make Embaddable class as primary key in inclusion class


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = CustomUser.CustomUserEnum.CUSTOM_USER)
public class CustomUser implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = CustomUserEnum.USERNAME)
    private String username;

    @Column(name = CustomUserEnum.PASSWORD)
    private String password;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return new ArrayList<>();
    }

    static final class CustomUserEnum {
        static final String CUSTOM_USER = "CUSTOM_USER";
        private static final String USERNAME = "username";
        private static final String PASSWORD = "password";
    }
}
