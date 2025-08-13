package com.example.examOpenFeing.service.impl;

import com.example.examOpenFeing.client.PetClient;
import com.example.examOpenFeing.model.Pet;
import com.example.examOpenFeing.reponse.PetResponse;
import com.example.examOpenFeing.service.PetService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.UUID;

@Service
@Slf4j
public class PetServiceImpl implements PetService {

    @Autowired
    private PetClient petClient;

    @Override
    public Pet getPetById(Long id) {
       Pet pet = petClient.getPetById(id).getBody();
        log.info(String.valueOf(pet));
        return pet;
    }

    @Override
    public PetResponse createPet(Pet pet) {
        Pet createdPet = petClient.createPet(pet).getBody();
        log.info(String.valueOf(createdPet));
        return convertPetToPetResponse(createdPet);
    }

    private PetResponse convertPetToPetResponse(Pet pet) {
        PetResponse petResponse = new PetResponse();
        Timestamp currentTimeStamp = new Timestamp(System.currentTimeMillis());
        petResponse.setDateCreate(currentTimeStamp.toLocalDateTime());
        petResponse.setName(pet.getName());
        petResponse.setStatus(pet.getStatus());
        petResponse.setTransactionId(UUID.randomUUID());
        log.info(String.valueOf(petResponse));
        return petResponse;
    }
}
