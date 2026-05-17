package com.wuxia.backend.model;

public class AuthResponse {
    private boolean success;
    private String message;
    private String username;
    private String role;

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
    public void setSuccess(boolean success) { this.success = success; }
    public void setMessage(String message) { this.message = message; }
    public void setUsername(String username) { this.username = username; }
    public void setRole(String role) { this.role = role; }
}
