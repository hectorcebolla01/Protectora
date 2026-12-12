package com.joyfe.shelter.dto;

import com.joyfe.shelter.model.AnimalStatus;

// Cuerpo del PATCH: solo el campo que cambia. {"status": "ADOPTED"}
public record AnimalStatusChange(AnimalStatus status) {
}
