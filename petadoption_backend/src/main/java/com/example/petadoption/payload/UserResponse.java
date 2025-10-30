package com.example.petadoption.payload;

public class UserResponse {
    private String message;
    private Long id;
    private String username;
    private String email;
    private String role;

    public UserResponse(String message) {
        this.message = message;
    }

    public UserResponse(String message, Long id, String username, String email, String role) {
        this.message = message;
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
    }

    // Getters & Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
