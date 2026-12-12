package com.joyfe.shelter.exception;

// Excepción base del dominio: todas las de la protectora heredan de ella.
// Es unchecked (RuntimeException), así que no hace falta declararla con throws.
public abstract class ShelterDomainException extends RuntimeException {

    protected ShelterDomainException(String message) {
        super(message);
    }
}
