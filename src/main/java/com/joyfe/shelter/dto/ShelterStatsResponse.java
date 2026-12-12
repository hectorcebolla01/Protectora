package com.joyfe.shelter.dto;

import com.joyfe.shelter.model.Species;

import java.util.Map;

// Resumen calculado con Streams: no se guarda en ningún sitio, se calcula en cada petición.
public record ShelterStatsResponse(Long shelterId, String shelterName, int totalAnimals,
                                   Map<Species, Long> animalsBySpecies, long availableAnimals,
                                   double averageAge, int freePlaces) {
}
