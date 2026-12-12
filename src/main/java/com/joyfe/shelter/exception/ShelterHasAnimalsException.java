package com.joyfe.shelter.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 409 al borrar una protectora que todavía tiene animales.
@ResponseStatus(HttpStatus.CONFLICT)
public class ShelterHasAnimalsException extends ShelterDomainException {

    public ShelterHasAnimalsException(Long id, int animals) {
        super("La protectora " + id + " tiene " + animals + " animales y no se puede borrar");
    }
}
