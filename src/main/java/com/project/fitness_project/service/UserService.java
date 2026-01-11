package com.project.fitness_project.service;

import com.project.fitness_project.dto.LoginRequest;
import com.project.fitness_project.dto.RegisterRequest;
import com.project.fitness_project.dto.UserResponse;
import com.project.fitness_project.model.User;
import com.project.fitness_project.model.UserRole;
import com.project.fitness_project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse register(RegisterRequest request) {

        UserRole role= request.getRole()!=null? request.getRole() : UserRole.USER;
        User user=User.builder()
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

//        User user = new User(
//                null,
//                request.getEmail(),
//                request.getPassword(),
//                request.getFirstName(),
//                request.getLastName(),
//                Instant.parse("2025-12-08T14:49:41.208Z")
//                        .atZone(ZoneOffset.UTC)
//                        .toLocalDateTime(),
//                Instant.parse("2025-12-08T14:49:41.208Z")
//                        .atZone(ZoneOffset.UTC)
//                        .toLocalDateTime(),
//                List.of(),
//                List.of()
//        );

        User saved = userRepository.save(user);

        return mapToResponse(saved);
    }

    public UserResponse mapToResponse(User saved) {
        UserResponse response = new UserResponse();
        response.setId(saved.getId().toString());
        response.setEmail(saved.getEmail());
        response.setPassword(saved.getPassword());
        response.setFirstName(saved.getFirstName());
        response.setLastName(saved.getLastName());
        response.setCreatedAt(saved.getCreatedAt());
        response.setUpdatedAt(saved.getUpdatedAt());
        return response;
    }

    public User authenticate(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail());
        if (user == null) {
           throw new RuntimeException("invalid credentials");
        }

        if (!passwordEncoder.matches(
                loginRequest.getPassword(), user.getPassword())) {

            throw new RuntimeException("invalid credentials");
        }
        return user;

    }


}
