package com.joyfe.shelter.dto;

import com.joyfe.shelter.model.ShelterType;

import java.time.LocalDate;

// Lo que envía el cliente para crear o reemplazar una protectora. El id no viene: lo genera el repositorio.
public record ShelterRequest(String name, String city, int capacity, ShelterType type, LocalDate foundedDate) {
}
