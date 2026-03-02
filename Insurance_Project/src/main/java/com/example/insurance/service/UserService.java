package com.example.insurance.service;

import com.example.insurance.dto.CreateUserRequest;
import com.example.insurance.model.Role;
import com.example.insurance.model.User;
import com.example.insurance.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User createUserByAdmin(CreateUserRequest request) {

        if(request.getRole() == Role.ADMIN ||
           request.getRole() == Role.POLICYHOLDER) {
            throw new RuntimeException("Invalid role assignment");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());

        return userRepository.save(user);
    }
}