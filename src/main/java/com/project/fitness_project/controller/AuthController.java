package com.project.fitness_project.controller;

import com.project.fitness_project.Security.JwtUtils;
import com.project.fitness_project.dto.*;
import com.project.fitness_project.model.User;
import com.project.fitness_project.repository.UserRepository;
import com.project.fitness_project.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid
            @RequestBody RegisterRequest registerRequest) {

        return ResponseEntity.ok(userService.register(registerRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest loginRequest) {
        User user=userService.authenticate(loginRequest);

//        User user = userRepository.findByEmail(loginRequest.getEmail());
//
//        if (user == null) {
//            return ResponseEntity.status(401).build();
//        }
//
//        if (!passwordEncoder.matches(
//                loginRequest.getPassword(), user.getPassword())) {
//
//            return ResponseEntity.status(401).build();
//        }

        // ✅ FIXED: convert ID to String
        String token = jwtUtils.generateToken(
                String.valueOf(user.getId()),
                user.getRole().name()
        );

        return ResponseEntity.ok(
                new LoginResponse(token, userService.mapToResponse(user))
        );
    }
}
