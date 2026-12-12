package com.joyfe.shelter.dto;

import com.joyfe.shelter.model.Species;

// El estado no se envía: un animal nuevo siempre empieza AVAILABLE. Se cambia con el PATCH.
public record AnimalRequest(String name, Species species, int age, Long shelterId) {
}
