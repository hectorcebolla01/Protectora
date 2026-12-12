package com.joyfe.shelter.mapper;

import com.joyfe.shelter.dto.AnimalRequest;
import com.joyfe.shelter.dto.AnimalResponse;
import com.joyfe.shelter.model.Animal;
import com.joyfe.shelter.model.AnimalStatus;
import com.joyfe.shelter.model.Shelter;
import org.springframework.stereotype.Component;

@Component
public class AnimalMapper {

    public Animal toEntity(Long id, AnimalRequest request, AnimalStatus status) {
        return new Animal(id, request.name(), request.species(), request.age(), status, request.shelterId());
    }

    // Recibe también la protectora para poder añadir su nombre a la respuesta
    public AnimalResponse toResponse(Animal animal, Shelter shelter) {
        return new AnimalResponse(animal.id(), animal.name(), animal.species(), animal.age(),
                animal.status(), shelter.id(), shelter.name());
    }
}
