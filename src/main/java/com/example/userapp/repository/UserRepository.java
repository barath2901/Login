package com.example.userapp.repository;

import com.example.userapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository gives us built-in methods: save(), findAll(), findById(), delete(), etc.
// We just need to extend it — no implementation needed!
public interface UserRepository extends JpaRepository<User, Long> {

    // Custom method to find a user by email
    // Spring Data JPA automatically generates the SQL for us based on the method name
    User findByEmail(String email);
}
