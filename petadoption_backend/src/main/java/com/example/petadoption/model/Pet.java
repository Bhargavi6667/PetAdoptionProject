package com.example.petadoption.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pets")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String type;
    private String breed;

    private double age;
    private double cost;
    private String imageUrl;

    @Column(length = 1000)
    private String description;

    // ✅ Added to mark pet as adopted or not
    private boolean adopted = false;

    public Pet() {}

    public Pet(String name, String type, String breed, double age, double cost, String imageUrl, String description) {
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.age = age;
        this.cost = cost;
        this.imageUrl = imageUrl;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public double getAge() { return age; }
    public void setAge(double age) { this.age = age; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isAdopted() { return adopted; }
    public void setAdopted(boolean adopted) { this.adopted = adopted; }
}
