package com.hospital.facility.controller;

import com.hospital.facility.entity.Bed;
import com.hospital.facility.repository.BedRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/beds")
@RequiredArgsConstructor
public class BedController {

    private final BedRepository bedRepository;

    @GetMapping
    public ResponseEntity<List<Bed>> getAll() {
        return ResponseEntity.ok(bedRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bed> getById(@PathVariable Long id) {
        return bedRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Bed> create(@Valid @RequestBody Bed entity) {
        Bed savedEntity = bedRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bed> update(@PathVariable Long id, @Valid @RequestBody Bed entity) {
        if (!bedRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Bed updatedEntity = bedRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!bedRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        bedRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
