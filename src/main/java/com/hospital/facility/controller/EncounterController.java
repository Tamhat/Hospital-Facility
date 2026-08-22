package com.hospital.facility.controller;

import com.hospital.facility.entity.Encounter;
import com.hospital.facility.repository.EncounterRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/encounters")
@RequiredArgsConstructor
public class EncounterController {

    private final EncounterRepository encounterRepository;

    @GetMapping
    public ResponseEntity<List<Encounter>> getAll() {
        return ResponseEntity.ok(encounterRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Encounter> getById(@PathVariable Long id) {
        return encounterRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Encounter> create(@Valid @RequestBody Encounter entity) {
        Encounter savedEntity = encounterRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Encounter> update(@PathVariable Long id, @Valid @RequestBody Encounter entity) {
        if (!encounterRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Encounter updatedEntity = encounterRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!encounterRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        encounterRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
