package com.joyfe.shelter;

import com.joyfe.shelter.model.Animal;
import com.joyfe.shelter.model.AnimalStatus;
import com.joyfe.shelter.model.Shelter;
import com.joyfe.shelter.model.ShelterType;
import com.joyfe.shelter.model.Species;
import com.joyfe.shelter.repository.AnimalRepository;
import com.joyfe.shelter.repository.ShelterRepository;

import java.time.LocalDate;

// Datos de prueba. Los id los da el repositorio con nextId(), como hará la BD.
// La protectora 5 (Huellas de Getafe) no tiene animales: sirve para probar el DELETE con 204.
public final class SampleData {

    private SampleData() {
    }

    public static void load(ShelterRepository shelters, AnimalRepository animals) {
        Shelter madrid = shelters.save(new Shelter(shelters.nextId(), "Patitas Madrid", "Madrid", 40,
                ShelterType.ASSOCIATION, LocalDate.of(2012, 3, 15)));
        Shelter alcala = shelters.save(new Shelter(shelters.nextId(), "Centro Municipal de Alcalá", "Alcalá de Henares", 80,
                ShelterType.PUBLIC, LocalDate.of(2005, 6, 1)));
        Shelter mostoles = shelters.save(new Shelter(shelters.nextId(), "Bigotes Felices", "Móstoles", 25,
                ShelterType.ASSOCIATION, LocalDate.of(2018, 10, 4)));
        Shelter leganes = shelters.save(new Shelter(shelters.nextId(), "Arca Leganés", "Leganés", 30,
                ShelterType.PRIVATE, LocalDate.of(2020, 1, 20)));
        shelters.save(new Shelter(shelters.nextId(), "Huellas de Getafe", "Getafe", 15,
                ShelterType.ASSOCIATION, LocalDate.of(2023, 5, 9)));

        animals.save(new Animal(animals.nextId(), "Toby", Species.DOG, 3, AnimalStatus.AVAILABLE, madrid.id()));
        animals.save(new Animal(animals.nextId(), "Luna", Species.CAT, 2, AnimalStatus.RESERVED, madrid.id()));
        animals.save(new Animal(animals.nextId(), "Rocky", Species.DOG, 7, AnimalStatus.AVAILABLE, madrid.id()));
        animals.save(new Animal(animals.nextId(), "Nala", Species.DOG, 1, AnimalStatus.AVAILABLE, alcala.id()));
        animals.save(new Animal(animals.nextId(), "Copo", Species.RABBIT, 2, AnimalStatus.AVAILABLE, alcala.id()));
        animals.save(new Animal(animals.nextId(), "Kiwi", Species.BIRD, 4, AnimalStatus.ADOPTED, alcala.id()));
        animals.save(new Animal(animals.nextId(), "Misu", Species.CAT, 5, AnimalStatus.AVAILABLE, mostoles.id()));
        animals.save(new Animal(animals.nextId(), "Simba", Species.CAT, 9, AnimalStatus.AVAILABLE, mostoles.id()));
        animals.save(new Animal(animals.nextId(), "Bruno", Species.DOG, 11, AnimalStatus.RESERVED, leganes.id()));
    }
}
