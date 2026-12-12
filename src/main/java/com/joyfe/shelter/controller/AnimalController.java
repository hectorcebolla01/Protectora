package com.joyfe.shelter.controller;

import com.joyfe.shelter.dto.AnimalRequest;
import com.joyfe.shelter.dto.AnimalResponse;
import com.joyfe.shelter.dto.AnimalStatusChange;
import com.joyfe.shelter.model.Species;
import com.joyfe.shelter.service.AnimalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/animals")
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    // 7. GET /api/v1/animals?species=DOG  (el filtro es opcional: sin él salen todos)
    @GetMapping
    public List<AnimalResponse> findAll(@RequestParam(required = false) Species species) {
        return animalService.findAll(species);
    }

    // 8. GET /api/v1/animals/{id}
    @GetMapping("/{id}")
    public AnimalResponse findById(@PathVariable Long id) {
        return animalService.findById(id);
    }

    // 9. POST /api/v1/animals (el shelterId va en el cuerpo) -> 201 + Location
    @PostMapping
    public ResponseEntity<AnimalResponse> create(@RequestBody AnimalRequest request) {
        AnimalResponse created = animalService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    // 10. DELETE /api/v1/animals/{id} -> 204
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        animalService.delete(id);
    }

    // Ampliación: PATCH /api/v1/animals/{id}  {"status": "ADOPTED"}
    @PatchMapping("/{id}")
    public AnimalResponse changeStatus(@PathVariable Long id, @RequestBody AnimalStatusChange change) {
        return animalService.changeStatus(id, change);
    }
}
