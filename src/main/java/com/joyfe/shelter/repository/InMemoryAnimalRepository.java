package com.joyfe.shelter.repository;

import com.joyfe.shelter.model.Animal;
import org.springframework.stereotype.Repository;
import com.joyfe.shelter.model.Species;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryAnimalRepository implements AnimalRepository {

    private final Map<Long, Animal> animals = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public Animal save(Animal animal) {
        animals.put(animal.id(), animal);
        return animal;
    }

    @Override
    public Optional<Animal> findById(Long id) {
        return Optional.ofNullable(animals.get(id));
    }

    @Override
    public List<Animal> findAll() {
        return animals.values().stream()
                .sorted(Comparator.comparing(Animal::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return animals.remove(id) != null;
    }

    @Override
    public int count() {
        return animals.size();
    }

    @Override
    public List<Animal> findByShelterId(Long shelterId) {
        return findAll().stream()
                .filter(animal -> animal.shelterId().equals(shelterId))
                .toList();
    }

    @Override
    public List<Animal> findBySpecies(Species species) {
        return findAll().stream()
                .filter(animal -> animal.species() == species)
                .toList();
    }
}
