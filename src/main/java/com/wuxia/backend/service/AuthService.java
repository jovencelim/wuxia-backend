package com.wuxia.backend.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final Map<String, String> passwords = new HashMap<>();
    private final Map<String, String> usernames = new HashMap<>();
    private final Map<String, String> roles = new HashMap<>();

    public String register(String email, String password, String username, String role) {
        if (passwords.containsKey(email)) return "Email already registered";
        if (username != null && usernames.containsValue(username)) return "Username already taken";
        passwords.put(email, password);
        usernames.put(email, username != null ? username : "");
        roles.put(email, role != null ? role : "reader");
        return null;
    }

    public boolean login(String email, String password) {
        return password.equals(passwords.get(email));
    }

    public String getUsername(String email) {
        return usernames.getOrDefault(email, "");
    }

    public String getRole(String email) {
        return roles.getOrDefault(email, "reader");
    }
}
