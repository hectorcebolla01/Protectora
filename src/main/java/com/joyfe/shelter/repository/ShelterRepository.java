package com.joyfe.shelter.repository;

import com.joyfe.shelter.model.Shelter;

import java.util.Optional;

public interface ShelterRepository extends Repository<Shelter, Long> {

    // El repositorio genera los id (con una BD será una secuencia)
    Long nextId();

    Optional<Shelter> findByNameIgnoreCase(String name);
}
