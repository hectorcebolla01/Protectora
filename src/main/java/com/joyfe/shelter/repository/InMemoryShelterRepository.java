package com.joyfe.shelter.repository;

import com.joyfe.shelter.model.Shelter;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Un único objeto (singleton) al que llegan peticiones de muchos hilos a la vez:
// ConcurrentHashMap y AtomicLong son seguros con varios hilos; HashMap y "count() + 1" no.
@Repository
public class InMemoryShelterRepository implements ShelterRepository {

    private final Map<Long, Shelter> shelters = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();   // incrementa y lee en un solo paso
    }

    @Override
    public Shelter save(Shelter shelter) {
        shelters.put(shelter.id(), shelter);
        return shelter;
    }

    @Override
    public Optional<Shelter> findById(Long id) {
        return Optional.ofNullable(shelters.get(id));
    }

    // ConcurrentHashMap no guarda el orden: ordenamos por id para dar siempre el mismo orden
    @Override
    public List<Shelter> findAll() {
        return shelters.values().stream()
                .sorted(Comparator.comparing(Shelter::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return shelters.remove(id) != null;
    }

    @Override
    public int count() {
        return shelters.size();
    }

    @Override
    public Optional<Shelter> findByNameIgnoreCase(String name) {
        return shelters.values().stream()
                .filter(shelter -> shelter.name().equalsIgnoreCase(name))
                .findFirst();
    }
}
