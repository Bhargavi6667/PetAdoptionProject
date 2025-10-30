package com.example.petadoption.service;

import com.example.petadoption.model.Pet;
import com.example.petadoption.repository.PetRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public Pet addPet(Pet pet) {
        return petRepository.save(pet);
    }

    public Optional<Pet> getPetById(Long id) {
        return petRepository.findById(id);
    }

    public Pet updatePet(Long id, Pet updatedPet) {
        return petRepository.findById(id)
                .map(p -> {
                    p.setName(updatedPet.getName());
                    p.setAge(updatedPet.getAge());
                    p.setType(updatedPet.getType());
                    p.setBreed(updatedPet.getBreed());
                    p.setDescription(updatedPet.getDescription());
                    p.setImageUrl(updatedPet.getImageUrl());
                    p.setCost(updatedPet.getCost());
                    p.setAdopted(updatedPet.isAdopted()); // ✅ now supported
                    return petRepository.save(p);
                })
                .orElse(null);
    }

    public void deletePet(Long id) {
        petRepository.deleteById(id);
    }
}
