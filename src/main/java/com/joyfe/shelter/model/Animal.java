package com.joyfe.shelter.model;

// Recurso secundario: cada animal pertenece a una protectora (guarda su shelterId).
public record Animal(Long id, String name, Species species, int age,
                     AnimalStatus status, Long shelterId) {
}
