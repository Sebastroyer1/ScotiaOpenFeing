package com.example.examOpenFeing.controller;

import com.example.examOpenFeing.model.Pet;
import com.example.examOpenFeing.reponse.PetResponse;
import com.example.examOpenFeing.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    @Autowired
    PetService petService;

    @GetMapping("/{id}")
    public Pet getPetById(@PathVariable Long id) {
        Pet pet = petService.getPetById(id);
        return  pet;
    }

    @PostMapping
    public PetResponse createPet(@RequestBody Pet pet) {
        PetResponse petResponse = petService.createPet(pet);
        return petResponse;
    }

}
