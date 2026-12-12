package com.joyfe.shelter.model;

import java.time.LocalDate;

// Recurso principal: una protectora de animales.
public record Shelter(Long id, String name, String city, int capacity,
                      ShelterType type, LocalDate foundedDate) {
}
