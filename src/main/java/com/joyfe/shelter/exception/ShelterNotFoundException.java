package com.joyfe.shelter.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 404 cuando la protectora no existe.
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ShelterNotFoundException extends ShelterDomainException {

    public ShelterNotFoundException(Long id) {
        super("No existe ninguna protectora con id " + id);
    }
}
