package com.example.userapp.service;

import com.example.userapp.model.User;
import com.example.userapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service marks this as a service class (business logic layer)
@Service
public class UserService {

    // Spring automatically injects the UserRepository here
    @Autowired
    private UserRepository userRepository;

    // Save a new user to the database
    public void registerUser(User user) {
        userRepository.save(user);
    }

    // Find a user by email (used for login check)
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Get all registered users (for the users table page)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Check if email already exists (to avoid duplicate signups)
    public boolean emailExists(String email) {
        return userRepository.findByEmail(email) != null;
    }
}
