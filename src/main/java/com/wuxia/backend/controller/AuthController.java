package com.wuxia.backend.controller;

import com.wuxia.backend.model.AuthRequest;
import com.wuxia.backend.model.AuthResponse;
import com.wuxia.backend.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody AuthRequest request) {
        String error = authService.register(request.getEmail(), request.getPassword(), request.getUsername(), request.getRole());
        boolean success = error == null;
        AuthResponse res = new AuthResponse();
        res.setSuccess(success);
        res.setMessage(success ? "Account created successfully" : error);
        if (success) {
            res.setUsername(request.getUsername());
            res.setRole(request.getRole());
        }
        return res;
    }

    @GetMapping("/user/{email}")
    public AuthResponse getUser(@PathVariable String email) {
        AuthResponse res = new AuthResponse();
        res.setSuccess(true);
        res.setUsername(authService.getUsername(email));
        res.setRole(authService.getRole(email));
        return res;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        boolean success = authService.login(request.getEmail(), request.getPassword());
        AuthResponse res = new AuthResponse();
        res.setSuccess(success);
        res.setMessage(success ? "Login successful" : "Invalid email or password");
        if (success) {
            res.setUsername(authService.getUsername(request.getEmail()));
            res.setRole(authService.getRole(request.getEmail()));
        }
        return res;
    }
}
