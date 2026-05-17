package com.wuxia.backend.controller;

import com.wuxia.backend.model.Novel;
import com.wuxia.backend.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/{email}/favorites")
    public void addFavorite(@PathVariable String email, @RequestBody Novel novel) {
        userService.addFavorite(email, novel);
    }

    @GetMapping("/{email}/favorites")
    public List<Novel> getFavorites(@PathVariable String email) {
        return userService.getFavorites(email);
    }

    @DeleteMapping("/{email}/favorites")
    public void removeFavorite(@PathVariable String email, @RequestParam String title) {
        userService.removeFavorite(email, title);
    }
}
