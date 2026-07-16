package com.example.secondhand.service;

import com.example.secondhand.dto.admin.AdminUserResponse;
import com.example.secondhand.entity.User;
import com.example.secondhand.entity.UserRole;
import com.example.secondhand.entity.UserStatus;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminUserService {

    private final UserRepository userRepository;

    public AdminUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<AdminUserResponse> getAllUsers(Integer adminId) {

        checkAdmin(adminId);

        List<User> users = userRepository.findAll();

        List<AdminUserResponse> responses = new ArrayList<>();

        for (User user : users) {
            AdminUserResponse response = makeUserResponse(user);
            responses.add(response);
        }

        return responses;
    }

    @Transactional
    public void blockUser(Integer targetUserId, Integer adminId) {

        checkAdmin(adminId);

        if (targetUserId.equals(adminId)) {
            throw new NotAllowedException("Admin can't block himself");
        }

        Optional<User> foundUser = userRepository.findById(targetUserId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (user.getUserRole() == UserRole.ADMIN) {
            throw new NotAllowedException("Admin users can't be blocked");
        }

        if (user.getUserStatus() == UserStatus.BLOCKED) {
            throw new NotAllowedException("User is already blocked");
        }

        user.setUserStatus(UserStatus.BLOCKED);
    }

    @Transactional
    public void activateUser(Integer targetUserId, Integer adminId) {

        checkAdmin(adminId);

        Optional<User> foundUser = userRepository.findById(targetUserId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (user.getUserStatus() == UserStatus.ACTIVE) {
            throw new NotAllowedException("User is already active");
        }

        user.setUserStatus(UserStatus.ACTIVE);
    }

    private User checkAdmin(Integer adminId) {

        Optional<User> foundUser = userRepository.findById(adminId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (user.getUserStatus() != UserStatus.ACTIVE) {
            throw new NotAllowedException("Account is not active");
        }

        if (user.getUserRole() != UserRole.ADMIN) {
            throw new NotAllowedException("Only admins can do this action");
        }

        return user;
    }

    private AdminUserResponse makeUserResponse(User user) {

        AdminUserResponse response = new AdminUserResponse(user.getId(), user.getFullName(), user.getUsername(), user.getPhoneNumber(), user.getEmail(), user.getUserRole().name(), user.getUserStatus().name(), user.getCreatedAt());

        return response;
    }
}