package com.joyfe.shelter.repository;

import java.util.List;
import java.util.Optional;

// Las operaciones que tiene cualquier repositorio, sea cual sea la entidad.
public interface Repository<T, ID> {

    T save(T item);

    Optional<T> findById(ID id);

    List<T> findAll();

    boolean deleteById(ID id);

    int count();
}
