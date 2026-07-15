package com.example.secondhand.service;

import com.example.secondhand.dto.auth.LoginRequest;
import com.example.secondhand.dto.auth.LoginResponse;
import com.example.secondhand.entity.User;
import com.example.secondhand.entity.UserStatus;
import com.example.secondhand.exception.InvalidPasswordException;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        Optional<User> foundUser = userRepository.findByUsername(request.getUsername());

        if (foundUser.isEmpty()) {
            throw new NotFoundException("Username not found");
        }

        User user = foundUser.get();

        if (user.getUserStatus() != UserStatus.ACTIVE) {
            throw new NotAllowedException("Account is blocked or not active");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidPasswordException("Password is wrong");
        }

        String token = jwtService.generateToken(
                user.getId(),
                user.getUsername(),
                user.getUserRole().name()
        );

        LoginResponse response = new LoginResponse(
                token,
                user.getId(),
                user.getUsername(),
                user.getUserRole().name()
        );

        return response;
    }
}