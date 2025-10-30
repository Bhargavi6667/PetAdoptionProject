package com.example.petadoption.service;

import com.example.petadoption.model.User;
import com.example.petadoption.repository.UserRepository;
import com.example.petadoption.payload.SignupRequest;
import com.example.petadoption.payload.LoginRequest;
import com.example.petadoption.payload.UserResponse;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public UserResponse signup(SignupRequest req) {
        if (userRepo.existsByUsername(req.getUsername())) {
            return new UserResponse("❌ Username already taken!");
        }
        if (userRepo.existsByEmail(req.getEmail())) {
            return new UserResponse("❌ Email already registered!");
        }

        String role = (req.getRole() == null || req.getRole().isEmpty())
                ? "USER"
                : req.getRole().toUpperCase();

        User newUser = new User(
                req.getUsername(),
                req.getEmail(),
                passwordEncoder.encode(req.getPassword()),
                role
        );

        userRepo.save(newUser);

        return new UserResponse(
                "✅ Signup successful!",
                newUser.getId(),
                newUser.getUsername(),
                newUser.getEmail(),
                newUser.getRole()
        );
    }

    public UserResponse login(LoginRequest req) {
        Optional<User> userOpt = userRepo.findByUsernameOrEmail(req.getUsernameOrEmail(), req.getUsernameOrEmail());

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(req.getPassword(), user.getPassword())) {
                return new UserResponse(
                        "✅ Login successful!",
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getRole()
                );
            }
        }

        return new UserResponse("❌ Invalid username/email or password!");
    }
}
