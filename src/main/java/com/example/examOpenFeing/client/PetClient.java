package com.example.examOpenFeing.client;

import com.example.examOpenFeing.model.Pet;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@FeignClient(name = "Swagger", url = "https://petstore.swagger.io/v2/pet")
public interface PetClient {

    @GetMapping("/{id}")
    ResponseEntity<Pet> getPetById(@PathVariable("id") Long id);

    @PostMapping
    ResponseEntity<Pet> createPet(@RequestBody Pet pet);
}
