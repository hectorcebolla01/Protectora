package com.joyfe.shelter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan.
// Escanea com.joyfe.shelter y sus subpaquetes: por eso esta clase va en el paquete raíz.
@SpringBootApplication
public class ShelterApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShelterApplication.class, args);
    }
}
