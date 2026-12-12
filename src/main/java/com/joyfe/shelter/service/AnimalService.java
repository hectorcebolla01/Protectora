package com.joyfe.shelter.service;

import com.joyfe.shelter.dto.AnimalRequest;
import com.joyfe.shelter.dto.AnimalResponse;
import com.joyfe.shelter.dto.AnimalStatusChange;
import com.joyfe.shelter.exception.AnimalNotFoundException;
import com.joyfe.shelter.exception.InvalidAnimalDataException;
import com.joyfe.shelter.exception.ShelterNotFoundException;
import com.joyfe.shelter.mapper.AnimalMapper;
import com.joyfe.shelter.model.Animal;
import com.joyfe.shelter.model.AnimalStatus;
import com.joyfe.shelter.model.Shelter;
import com.joyfe.shelter.model.Species;
import com.joyfe.shelter.repository.AnimalRepository;
import com.joyfe.shelter.repository.ShelterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    private static final int MIN_AGE = 0;
    private static final int MAX_AGE = 30;

    private final AnimalRepository animalRepository;
    private final ShelterRepository shelterRepository;
    private final AnimalMapper animalMapper;

    public AnimalService(AnimalRepository animalRepository, ShelterRepository shelterRepository,
                         AnimalMapper animalMapper) {
        this.animalRepository = animalRepository;
        this.shelterRepository = shelterRepository;
        this.animalMapper = animalMapper;
    }

    // El filtro se aplica aquí, en el servicio. Sin especie (null) salen todos.
    public List<AnimalResponse> findAll(Species species) {
        List<Animal> animals = species == null
                ? animalRepository.findAll()
                : animalRepository.findBySpecies(species);
        return animals.stream()
                .map(this::toResponse)
                .toList();
    }

    public AnimalResponse findById(Long id) {
        return toResponse(getAnimal(id));
    }

    public AnimalResponse create(AnimalRequest request) {
        // 1. La protectora tiene que existir (404) antes de guardar nada
        if (request.shelterId() == null) {
            throw new InvalidAnimalDataException("Hay que indicar el shelterId de la protectora");
        }
        Shelter shelter = getShelter(request.shelterId());
        // 2. Reglas propias del animal (400)
        if (request.age() < MIN_AGE || request.age() > MAX_AGE) {
            throw new InvalidAnimalDataException(
                    "La edad tiene que estar entre " + MIN_AGE + " y " + MAX_AGE + " años");
        }
        // 3. Un animal nuevo siempre empieza disponible para adopción
        Animal animal = animalMapper.toEntity(animalRepository.nextId(), request, AnimalStatus.AVAILABLE);
        return animalMapper.toResponse(animalRepository.save(animal), shelter);
    }

    public void delete(Long id) {
        getAnimal(id);
        animalRepository.deleteById(id);
    }

    // Ampliación: PATCH que cambia solo el estado
    public AnimalResponse changeStatus(Long id, AnimalStatusChange change) {
        Animal animal = getAnimal(id);
        if (change.status() == null) {
            throw new InvalidAnimalDataException("Hay que indicar el nuevo estado: AVAILABLE, RESERVED o ADOPTED");
        }
        // Los record no se modifican: se crea uno nuevo con el estado cambiado y se guarda encima
        Animal updated = new Animal(animal.id(), animal.name(), animal.species(), animal.age(),
                change.status(), animal.shelterId());
        return toResponse(animalRepository.save(updated));
    }

    private AnimalResponse toResponse(Animal animal) {
        return animalMapper.toResponse(animal, getShelter(animal.shelterId()));
    }

    private Animal getAnimal(Long id) {
        return animalRepository.findById(id)
                .orElseThrow(() -> new AnimalNotFoundException(id));
    }

    private Shelter getShelter(Long id) {
        return shelterRepository.findById(id)
                .orElseThrow(() -> new ShelterNotFoundException(id));
    }
}
