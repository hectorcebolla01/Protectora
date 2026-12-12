package com.joyfe.shelter.repository;

import com.joyfe.shelter.model.Animal;
import com.joyfe.shelter.model.Species;

import java.util.List;

public interface AnimalRepository extends Repository<Animal, Long> {

    Long nextId();

    List<Animal> findByShelterId(Long shelterId);

    List<Animal> findBySpecies(Species species);
}
