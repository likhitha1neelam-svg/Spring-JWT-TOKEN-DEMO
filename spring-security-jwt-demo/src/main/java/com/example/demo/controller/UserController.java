package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager; // Used to authenticate user
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken; // Holds username + password
import org.springframework.security.core.userdetails.UserDetails; // Represents logged-in user details
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.ecommerence.jwtutil.JWTUtil; // JWT utility class
import com.example.demo.ecommerence.service.CustomUserDetailService; // Loads user from DB
import com.example.demo.ecommerence.service.UserService; // Handles user registration
import com.example.demo.ecommerence.userDTO.UserDTO; // Request DTO

@RestController // Marks this class as REST API controller
@RequestMapping("/auth") // Base URL -> /auth
public class UserController {

    @Autowired
    private CustomUserDetailService service; // Used to fetch user from DB

    @Autowired
    private JWTUtil jwtUtil; // Used to generate JWT token

    @Autowired
    private AuthenticationManager authenticationManager; // Used to authenticate login request

    @Autowired
    private UserService userService; // Used for registration logic

    /*
     * LOGIN FLOW:
     * 1. Receive username & password
     * 2. Authenticate using AuthenticationManager
     * 3. Load user from DB
     * 4. Generate JWT token
     * 5. Return token
     */
    @PostMapping("/login") // API: POST /auth/login
    public String login(@RequestBody UserDTO dto) { // Request body contains username & password

        try {
            // 1️⃣ Authenticate user using username + password
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            dto.getUserNamee(), // username from request
                            dto.getPassword()   // password from request
                    )
            );
        } catch (Exception e) {
            // If authentication fails (wrong username/password)
            throw new RuntimeException("Invalid username or password");
        }

        // 2️⃣ Load user details from DB after successful authentication
        UserDetails userDetails = service.loadUserByUsername(dto.getUserNamee());

        // 3️⃣ Generate JWT token using username
        return jwtUtil.generateToken(userDetails.getUsername());
    }

    /*
     * REGISTER FLOW:
     * 1. Receive user details
     * 2. Save user in DB (password encoded in service layer)
     * 3. Return success message
     */
    @PostMapping("/register") // API: POST /auth/register
    public String register(@RequestBody UserDTO user) {

        // Save user into database (service handles encoding + saving)
        userService.saveUser(user);

        // Return success message
        return "User Registered Successfully";
    }
}