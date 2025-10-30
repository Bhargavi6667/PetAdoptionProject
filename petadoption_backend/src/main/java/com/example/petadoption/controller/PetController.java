package com.example.petadoption.controller;

import com.example.petadoption.model.Pet;
import com.example.petadoption.service.PetService;
import com.example.petadoption.service.ImageUploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin(origins = "http://localhost:5173")
public class PetController {

    private final PetService petService;
    private final ImageUploadService imageUploadService;

    @Autowired
    public PetController(PetService petService, ImageUploadService imageUploadService) {
        this.petService = petService;
        this.imageUploadService = imageUploadService;
    }

    @GetMapping
    public List<Pet> getPets() {
        return petService.getAllPets();
    }

    @PostMapping("/upload")
    public Pet addPet(
            @RequestParam("name") String name,
            @RequestParam("type") String type,
            @RequestParam("age") double age,
            @RequestParam("breed") String breed,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("cost") double cost,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) throws IOException {

        Pet pet = new Pet();
        pet.setName(name);
        pet.setType(type);
        pet.setAge(age);
        pet.setBreed(breed);
        pet.setDescription(description);
        pet.setCost(cost);

        if (file != null && !file.isEmpty()) {
            String imageUrl = imageUploadService.uploadImage(file);
            pet.setImageUrl(imageUrl);
        }

        return petService.addPet(pet);
    }

    @PutMapping("/{id}")
    public Pet updatePet(
            @PathVariable Long id,
            @RequestParam("name") String name,
            @RequestParam("type") String type,
            @RequestParam("age") double age,
            @RequestParam("breed") String breed,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("cost") double cost,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) throws IOException {

        Pet pet = new Pet();
        pet.setName(name);
        pet.setType(type);
        pet.setAge(age);
        pet.setBreed(breed);
        pet.setDescription(description);
        pet.setCost(cost);

        if (file != null && !file.isEmpty()) {
            String imageUrl = imageUploadService.uploadImage(file);
            pet.setImageUrl(imageUrl);
        }

        return petService.updatePet(id, pet);
    }

    @DeleteMapping("/{id}")
    public void deletePet(@PathVariable Long id) {
        petService.deletePet(id);
    }
}
