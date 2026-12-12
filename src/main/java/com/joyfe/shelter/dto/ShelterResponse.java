package com.joyfe.shelter.dto;

import com.joyfe.shelter.model.ShelterType;

import java.time.LocalDate;

public record ShelterResponse(Long id, String name, String city, int capacity,
                              ShelterType type, LocalDate foundedDate) {
}
