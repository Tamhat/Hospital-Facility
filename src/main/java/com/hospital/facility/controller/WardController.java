package com.hospital.facility.controller;

import com.hospital.facility.entity.Ward;
import com.hospital.facility.repository.WardRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/wards")
@RequiredArgsConstructor
public class WardController {

    private final WardRepository wardRepository;

    @GetMapping
    public ResponseEntity<List<Ward>> getAll() {
        return ResponseEntity.ok(wardRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ward> getById(@PathVariable Long id) {
        return wardRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Ward> create(@Valid @RequestBody Ward entity) {
        Ward savedEntity = wardRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ward> update(@PathVariable Long id, @Valid @RequestBody Ward entity) {
        if (!wardRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Ward updatedEntity = wardRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!wardRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        wardRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
