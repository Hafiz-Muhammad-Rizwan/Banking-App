package com.tutofox.Banking.App.DTO;

import java.time.LocalDateTime;

import com.tutofox.Banking.App.DAL.Entity.Role;

public class UserResponseDTO {

	private Long id;
    private String username;
    private String email;
    private Role role;
    private LocalDateTime createdAt;

    // ===== Getters =====

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // ===== Setters =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
  
}
