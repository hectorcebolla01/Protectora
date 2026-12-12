package com.joyfe.shelter.service;

import com.joyfe.shelter.dto.AnimalResponse;
import com.joyfe.shelter.dto.ShelterRequest;
import com.joyfe.shelter.dto.ShelterResponse;
import com.joyfe.shelter.dto.ShelterStatsResponse;
import com.joyfe.shelter.exception.ShelterAlreadyExistsException;
import com.joyfe.shelter.exception.ShelterHasAnimalsException;
import com.joyfe.shelter.exception.ShelterNotFoundException;
import com.joyfe.shelter.mapper.AnimalMapper;
import com.joyfe.shelter.mapper.ShelterMapper;
import com.joyfe.shelter.model.Animal;
import com.joyfe.shelter.model.AnimalStatus;
import com.joyfe.shelter.model.Shelter;
import com.joyfe.shelter.model.Species;
import com.joyfe.shelter.repository.AnimalRepository;
import com.joyfe.shelter.repository.ShelterRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Aquí están las reglas de las protectoras. El controller solo traduce HTTP y el repositorio solo guarda.
@Service
public class ShelterService {

    private final ShelterRepository shelterRepository;
    private final AnimalRepository animalRepository;
    private final ShelterMapper shelterMapper;
    private final AnimalMapper animalMapper;

    // Inyección por constructor: Spring pasa los beans al crear el servicio (sin @Autowired)
    public ShelterService(ShelterRepository shelterRepository, AnimalRepository animalRepository,
                          ShelterMapper shelterMapper, AnimalMapper animalMapper) {
        this.shelterRepository = shelterRepository;
        this.animalRepository = animalRepository;
        this.shelterMapper = shelterMapper;
        this.animalMapper = animalMapper;
    }

    public List<ShelterResponse> findAll() {
        return shelterRepository.findAll().stream()
                .map(shelterMapper::toResponse)
                .toList();
    }

    public ShelterResponse findById(Long id) {
        return shelterMapper.toResponse(getShelter(id));
    }

    public ShelterResponse create(ShelterRequest request) {
        // 409 si ya hay una protectora con ese nombre
        if (shelterRepository.findByNameIgnoreCase(request.name()).isPresent()) {
            throw new ShelterAlreadyExistsException(request.name());
        }
        Shelter saved = shelterRepository.save(shelterMapper.toEntity(shelterRepository.nextId(), request));
        return shelterMapper.toResponse(saved);
    }

    public ShelterResponse replace(Long id, ShelterRequest request) {
        getShelter(id);   // 404 si no existe
        // 409 si el nombre lo tiene OTRA protectora (si es la misma, no pasa nada)
        shelterRepository.findByNameIgnoreCase(request.name())
                .filter(other -> !other.id().equals(id))
                .ifPresent(other -> {
                    throw new ShelterAlreadyExistsException(request.name());
                });
        Shelter saved = shelterRepository.save(shelterMapper.toEntity(id, request));
        return shelterMapper.toResponse(saved);
    }

    public void delete(Long id) {
        getShelter(id);
        int animals = animalRepository.findByShelterId(id).size();
        if (animals > 0) {
            throw new ShelterHasAnimalsException(id, animals);
        }
        shelterRepository.deleteById(id);
    }

    // Subrecurso: GET /shelters/{id}/animals
    public List<AnimalResponse> animalsOf(Long id) {
        Shelter shelter = getShelter(id);   // 404 si la protectora no existe
        return animalRepository.findByShelterId(id).stream()
                .map(animal -> animalMapper.toResponse(animal, shelter))
                .toList();
    }

    // Ampliación: resumen calculado con Streams
    public ShelterStatsResponse stats(Long id) {
        Shelter shelter = getShelter(id);
        List<Animal> animals = animalRepository.findByShelterId(id);

        Map<Species, Long> bySpecies = animals.stream()
                .collect(Collectors.groupingBy(Animal::species, Collectors.counting()));
        long available = animals.stream()
                .filter(animal -> animal.status() == AnimalStatus.AVAILABLE)
                .count();
        double averageAge = animals.stream()
                .mapToInt(Animal::age)
                .average()
                .orElse(0);   // sin animales, la media es 0

        return new ShelterStatsResponse(shelter.id(), shelter.name(), animals.size(), bySpecies,
                available, averageAge, shelter.capacity() - animals.size());
    }

    private Shelter getShelter(Long id) {
        return shelterRepository.findById(id)
                .orElseThrow(() -> new ShelterNotFoundException(id));
    }
}
