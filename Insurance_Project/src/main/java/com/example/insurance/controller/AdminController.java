package com.example.insurance.controller;

import com.example.insurance.dto.CreateUserRequest;
import com.example.insurance.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create-user")
    public String createUser(@RequestBody CreateUserRequest request) {
        userService.createUserByAdmin(request);
        return "User created successfully";
    }
}