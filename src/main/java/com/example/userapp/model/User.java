package com.example.userapp.model;

import jakarta.persistence.*;
import lombok.Data;

// @Entity tells JPA that this class maps to a database table
@Entity
@Table(name = "users")
@Data  // Lombok auto-generates getters, setters, toString, etc.
public class User {

    // Primary key — auto incremented by MySQL
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Name of the user
    @Column(nullable = false)
    private String name;

    // Email must be unique — no two users can have the same email
    @Column(nullable = false, unique = true)
    private String email;

    // Password stored as plain text (for simplicity — use hashing in real apps!)
    @Column(nullable = false)
    private String password;

    // Phone number
    private String phone;
}
