package com.example.authservice.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class UserInfo {
    @Id
    private String id;       // <--- this is the user ID
    private String username;
    private String password;
    private Set<String> roles;
}
