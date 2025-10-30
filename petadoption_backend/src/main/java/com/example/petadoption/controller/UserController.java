package com.example.petadoption.controller;

import com.example.petadoption.model.Pet;
import com.example.petadoption.model.User;
import com.example.petadoption.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173") // ✅ match your frontend port
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ✅ Get all pets adopted by a user
    @GetMapping("/{userId}/adopted-pets")
    public Set<Pet> getAdoptedPets(@PathVariable Long userId) throws Exception {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new Exception("User not found"));
        return user.getAdoptedPets();
    }
}
