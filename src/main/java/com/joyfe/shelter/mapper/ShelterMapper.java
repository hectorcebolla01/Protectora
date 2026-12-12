package com.joyfe.shelter.mapper;

import com.joyfe.shelter.dto.ShelterRequest;
import com.joyfe.shelter.dto.ShelterResponse;
import com.joyfe.shelter.model.Shelter;
import org.springframework.stereotype.Component;

// Convierte entre el modelo y los DTOs. No tiene reglas: solo copia campos.
@Component
public class ShelterMapper {

    public Shelter toEntity(Long id, ShelterRequest request) {
        return new Shelter(id, request.name(), request.city(), request.capacity(),
                request.type(), request.foundedDate());
    }

    public ShelterResponse toResponse(Shelter shelter) {
        return new ShelterResponse(shelter.id(), shelter.name(), shelter.city(), shelter.capacity(),
                shelter.type(), shelter.foundedDate());
    }
}
