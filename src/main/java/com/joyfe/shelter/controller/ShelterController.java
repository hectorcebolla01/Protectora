package com.joyfe.shelter.controller;

import com.joyfe.shelter.dto.AnimalResponse;
import com.joyfe.shelter.dto.ShelterRequest;
import com.joyfe.shelter.dto.ShelterResponse;
import com.joyfe.shelter.dto.ShelterStatsResponse;
import com.joyfe.shelter.service.ShelterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

// Solo HTTP: lee la petición, llama al servicio y construye la respuesta.
// Los errores (404, 409) los lanza el servicio como excepciones con @ResponseStatus.
@RestController
@RequestMapping("/api/v1/shelters")
public class ShelterController {

    private final ShelterService shelterService;

    public ShelterController(ShelterService shelterService) {
        this.shelterService = shelterService;
    }

    // 1. GET /api/v1/shelters
    @GetMapping
    public List<ShelterResponse> findAll() {
        return shelterService.findAll();
    }

    // 2. GET /api/v1/shelters/{id}
    @GetMapping("/{id}")
    public ShelterResponse findById(@PathVariable Long id) {
        return shelterService.findById(id);
    }

    // 3. POST /api/v1/shelters -> 201 + Location
    @PostMapping
    public ResponseEntity<ShelterResponse> create(@RequestBody ShelterRequest request) {
        ShelterResponse created = shelterService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()   // http://localhost:8080/api/v1/shelters
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    // 4. PUT /api/v1/shelters/{id}
    @PutMapping("/{id}")
    public ShelterResponse replace(@PathVariable Long id, @RequestBody ShelterRequest request) {
        return shelterService.replace(id, request);
    }

    // 5. DELETE /api/v1/shelters/{id} -> 204 sin cuerpo
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        shelterService.delete(id);
    }

    // 6. GET /api/v1/shelters/{id}/animals (subrecurso)
    @GetMapping("/{id}/animals")
    public List<AnimalResponse> animals(@PathVariable Long id) {
        return shelterService.animalsOf(id);
    }

    // Ampliación: GET /api/v1/shelters/{id}/stats
    @GetMapping("/{id}/stats")
    public ShelterStatsResponse stats(@PathVariable Long id) {
        return shelterService.stats(id);
    }
}
