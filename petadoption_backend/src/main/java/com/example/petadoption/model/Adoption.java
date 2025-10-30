package com.example.petadoption.model;

import jakarta.persistence.*;

@Entity
@Table(name = "adoptions")
public class Adoption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long petId;

    public Adoption() {}

    public Adoption(Long userId, Long petId) {
        this.userId = userId;
        this.petId = petId;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getPetId() { return petId; }

    public void setId(Long id) { this.id = id; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setPetId(Long petId) { this.petId = petId; }
}
