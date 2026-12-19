
package com.medicare.backend.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.medicare.backend.dto.LoginRequest;
import com.medicare.backend.dto.RegisterRequest;
import com.medicare.backend.entity.User;
import com.medicare.backend.service.UserService;
import com.medicare.backend.security.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {

        try {
            User user = new User();

            user.setFullName(request.getFullName());
            user.setEmail(request.getEmail());
            user.setPassword(request.getPassword());

            User registeredUser = userService.registerUser(user);

            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "Registration Successful!",
                "id", registeredUser.getId(),
                "fullName", registeredUser.getFullName(),
                "email", registeredUser.getEmail(),
                "role", registeredUser.getRole()
            ));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {

        try {
            User user = userService.loginUser(
                request.getEmail(),
                request.getPassword()
            );

            String token = jwtService.generateToken(user.getEmail());

            return ResponseEntity.ok(Map.of(
                "message", "Login Successful!",
                "token", token,
                "id", user.getId(),
                "fullName", user.getFullName(),
                "email", user.getEmail(),
                "role", user.getRole()
            ));

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(e.getMessage());
        }
    }
}
