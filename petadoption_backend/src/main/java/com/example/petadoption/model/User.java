package com.example.petadoption.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // e.g., "USER" or "ADMIN"

    // 👇 Added relationship to track adopted pets
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "user_adopted_pets",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "pet_id")
    )
    private Set<Pet> adoptedPets = new HashSet<>();

    // Constructors
    public User() {}

    public User(String username, String email, String password, String role) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Set<Pet> getAdoptedPets() { return adoptedPets; }
    public void setAdoptedPets(Set<Pet> adoptedPets) { this.adoptedPets = adoptedPets; }

    public void addAdoptedPet(Pet pet) {
        this.adoptedPets.add(pet);
    }

    public void removeAdoptedPet(Pet pet) {
        this.adoptedPets.remove(pet);
    }
}
