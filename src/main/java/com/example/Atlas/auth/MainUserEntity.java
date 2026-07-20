package com.example.Atlas.auth;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;


@Document(collection ="MainUsers")
public class MainUserEntity {
    @Id
    private String id;

    private String username;   // lowercase, unique
    private String password;   // BCrypt hash
    private List<String> roles; // e.g. ["USER"]

    // getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }
}