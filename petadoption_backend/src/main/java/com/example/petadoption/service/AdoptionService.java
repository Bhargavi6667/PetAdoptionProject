package com.example.petadoption.service;

import com.example.petadoption.model.Adoption;
import com.example.petadoption.model.Pet;
import com.example.petadoption.repository.AdoptionRepository;
import com.example.petadoption.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdoptionService {

    private final AdoptionRepository adoptionRepository;
    private final PetRepository petRepository;

    public AdoptionService(AdoptionRepository adoptionRepository, PetRepository petRepository) {
        this.adoptionRepository = adoptionRepository;
        this.petRepository = petRepository;
    }

    public List<Pet> getAdoptedPetsByUser(Long userId) {
        List<Adoption> adoptions = adoptionRepository.findByUserId(userId);
        return adoptions.stream()
                .map(a -> petRepository.findById(a.getPetId()).orElse(null))
                .filter(p -> p != null)
                .collect(Collectors.toList());
    }
}
