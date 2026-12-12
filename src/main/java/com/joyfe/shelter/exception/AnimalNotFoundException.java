package com.joyfe.shelter.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 404 cuando el animal no existe.
@ResponseStatus(HttpStatus.NOT_FOUND)
public class AnimalNotFoundException extends ShelterDomainException {

    public AnimalNotFoundException(Long id) {
        super("No existe ningún animal con id " + id);
    }
}
