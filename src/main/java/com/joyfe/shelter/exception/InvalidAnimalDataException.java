package com.joyfe.shelter.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 400 cuando los datos de un animal no cumplen las reglas (edad fuera de rango...).
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidAnimalDataException extends ShelterDomainException {

    public InvalidAnimalDataException(String message) {
        super(message);
    }
}
