package com.example.secondhand.repository;

import com.example.secondhand.entity.User;
import com.example.secondhand.entity.UserRole;
import com.example.secondhand.entity.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByUsername(String username);
    Optional<User> findByPhoneNumber(String phoneNumber);
    Optional<User> findByEmail(String email);

    boolean existsByUsername(String username);
    boolean existsByPhoneNumber(String phoneNumber);
    boolean existsByEmail(String email);

    List<User> findAllByUserRole(UserRole userRole);
    List<User> findAllByUserStatus(UserStatus userStatus);
}
