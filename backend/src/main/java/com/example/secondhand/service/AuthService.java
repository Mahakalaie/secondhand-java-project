package com.example.secondhand.service;

import com.example.secondhand.dto.auth.LoginRequest;
import com.example.secondhand.dto.auth.LoginResponse;
import com.example.secondhand.entity.User;
import com.example.secondhand.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public LoginResponse login(LoginRequest request) {

        Optional<User> foundUser = userRepository.findByUsername(request.getUsername());

        if (foundUser.isEmpty()) {
            throw new RuntimeException("Invalid username or password");
        }

        User user = foundUser.get();

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        String token = "temporary-token";

        LoginResponse response = new LoginResponse(token, user.getId(), user.getUsername(), user.getUserRole().name());

        return response;
    }
}