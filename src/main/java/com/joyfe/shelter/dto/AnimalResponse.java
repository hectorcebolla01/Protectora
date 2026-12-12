package com.joyfe.shelter.dto;

import com.joyfe.shelter.model.AnimalStatus;
import com.joyfe.shelter.model.Species;

// Añade el nombre de la protectora, que no está en el modelo Animal: para eso sirve el DTO.
public record AnimalResponse(Long id, String name, Species species, int age, AnimalStatus status,
                             Long shelterId, String shelterName) {
}
