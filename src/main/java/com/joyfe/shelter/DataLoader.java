package com.joyfe.shelter;

import com.joyfe.shelter.repository.AnimalRepository;
import com.joyfe.shelter.repository.ShelterRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// Carga los datos de ejemplo al arrancar, mientras no tengamos base de datos.
@Component
public class DataLoader implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final ShelterRepository shelters;
    private final AnimalRepository animals;

    public DataLoader(ShelterRepository shelters, AnimalRepository animals) {
        this.shelters = shelters;
        this.animals = animals;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.load(shelters, animals);
        log.info("Datos de ejemplo cargados: {} protectoras y {} animales", shelters.count(), animals.count());
    }
}
