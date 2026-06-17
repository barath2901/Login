package com.example.userapp.controller;

import com.example.userapp.model.User;
import com.example.userapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// @Controller handles HTTP requests and returns HTML template names
@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // ─────────────────────────────────────────────
    // LOGIN
    // ─────────────────────────────────────────────

    // Show the login page
    @GetMapping("/")
    public String showLoginPage() {
        return "login"; // returns login.html from templates/
    }

    // Handle login form submission
    @PostMapping("/login")
    public String handleLogin(@RequestParam String email,
                              @RequestParam String password,
                              Model model) {

        User user = userService.findByEmail(email);

        if (user == null) {
            // Email not found
            model.addAttribute("error", "No account found with that email.");
            return "login";
        }

        if (!user.getPassword().equals(password)) {
            // Wrong password
            model.addAttribute("error", "Incorrect password. Please try again.");
            return "login";
        }

        // Login successful — redirect to users list page
        return "redirect:/users";
    }

    // ─────────────────────────────────────────────
    // SIGNUP
    // ─────────────────────────────────────────────

    // Show the signup page
    @GetMapping("/signup")
    public String showSignupPage() {
        return "signup"; // returns signup.html from templates/
    }

    // Handle signup form submission
    @PostMapping("/signup")
    public String handleSignup(@RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String phone,
                               Model model) {

        // Check if email already used
        if (userService.emailExists(email)) {
            model.addAttribute("error", "This email is already registered. Please login.");
            return "signup";
        }

        // Create a new User object and save to DB
        User newUser = new User();
        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPassword(password);
        newUser.setPhone(phone);

        userService.registerUser(newUser);

        // After signup, go to login with a success message
        model.addAttribute("success", "Account created successfully! Please login.");
        return "login";
    }

    // ─────────────────────────────────────────────
    // USERS TABLE PAGE
    // ─────────────────────────────────────────────

    // Show the page with all registered users in a table
    @GetMapping("/users")
    public String showUsersPage(Model model) {
        // Fetch all users from the database and pass to the HTML template
        model.addAttribute("users", userService.getAllUsers());
        return "users"; // returns users.html from templates/
    }
}
