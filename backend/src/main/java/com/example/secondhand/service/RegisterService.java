package com.example.secondhand.service;

import com.example.secondhand.dto.register.RegisterRequest;
import com.example.secondhand.entity.User;
import com.example.secondhand.exception.AlreadyExistsException;
import com.example.secondhand.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegisterService {

    private final UserRepository userRepository;
    //for securely saving the password
    private final PasswordEncoder passwordEncoder;

    public RegisterService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterRequest request) {
        if(userRepository.existsByUsername(request.getUsername()))
            throw new AlreadyExistsException("this username is taken");
        if(userRepository.existsByPhoneNumber(request.getPhoneNumber()))
            throw new AlreadyExistsException("an account with this phone number already exists");

        User user = new User(request.getFullName(), request.getUsername(), passwordEncoder.encode(request.getPassword()),
                request.getPhoneNumber(), request.getEmail());

        userRepository.save(user);
    }
}
