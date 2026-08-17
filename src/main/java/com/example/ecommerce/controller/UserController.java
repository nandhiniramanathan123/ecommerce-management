package com.example.ecommerce.controller;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {

        return userService.register(user);
    }

    @PostMapping("/login")
    public User login(
            @RequestBody Map<String, String> data) {

        String email = data.get("email");
        String password = data.get("password");

        return userService.login(email, password);
    }

    @GetMapping
    public List<User> getAllUsers() {

        return userService.getAllUsers();
    }
}
