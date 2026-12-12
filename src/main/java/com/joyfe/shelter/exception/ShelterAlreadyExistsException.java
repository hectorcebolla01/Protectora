package com.joyfe.shelter.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 409 al crear o modificar una protectora con un nombre que ya tiene otra.
@ResponseStatus(HttpStatus.CONFLICT)
public class ShelterAlreadyExistsException extends ShelterDomainException {

    public ShelterAlreadyExistsException(String name) {
        super("Ya existe una protectora con el nombre " + name);
    }
}
