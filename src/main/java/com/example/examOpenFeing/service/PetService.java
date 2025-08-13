package com.example.examOpenFeing.service;

import com.example.examOpenFeing.model.Pet;
import com.example.examOpenFeing.reponse.PetResponse;

public interface PetService {

    Pet getPetById(Long id);
    PetResponse createPet(Pet pet);
}
