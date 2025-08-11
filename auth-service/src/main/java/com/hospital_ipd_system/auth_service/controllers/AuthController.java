package com.hospital_ipd_system.auth_service.controllers;

import com.hospital_ipd_system.auth_service.config.JWTConfig;
import com.hospital_ipd_system.auth_service.entities.User;
import com.hospital_ipd_system.auth_service.repositories.UserRepository;
import com.hospital_ipd_system.auth_service.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private final JWTConfig jwtConfig;

    @Autowired
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    AuthService service;

    @Autowired
    private UserRepository userRepository;

    public AuthController(JWTConfig jwtConfig, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder) {
        this.jwtConfig = jwtConfig;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String email, @RequestParam String password){
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );
        } catch (AuthenticationException e) {
//            e.printStackTrace();
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String role = user.getRole().name();
        String token = jwtConfig.generateToken(email, role);
        return ResponseEntity.ok(token);
    }


    @PostMapping("/admin/staff")
    public ResponseEntity<?> enroll(@RequestBody User user) {

        try {
            User createdUser = service.enrollStaff(user);
            return ResponseEntity.ok(createdUser);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to enroll staff: " + e.getMessage());
        }
    }

    @GetMapping("/admin/staff")
    public ResponseEntity<List<User>> filter(@RequestParam String name, @RequestParam String mobilePrefix) {
        return ResponseEntity.ok(service.filterStaff(name, mobilePrefix));
    }

    @GetMapping("/user/profile")
    public ResponseEntity<User> profile(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7).trim();
        String email = jwtConfig.extractUsername(token);
        return ResponseEntity.ok(service.getProfile(email));
    }
}
