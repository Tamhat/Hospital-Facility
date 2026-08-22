package com.hospital.facility.controller;

import com.hospital.facility.entity.VitalSigns;
import com.hospital.facility.repository.VitalSignsRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vital-signss")
@RequiredArgsConstructor
public class VitalSignsController {

    private final VitalSignsRepository vitalSignsRepository;

    @GetMapping
    public ResponseEntity<List<VitalSigns>> getAll() {
        return ResponseEntity.ok(vitalSignsRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VitalSigns> getById(@PathVariable Long id) {
        return vitalSignsRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<VitalSigns> create(@Valid @RequestBody VitalSigns entity) {
        VitalSigns savedEntity = vitalSignsRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VitalSigns> update(@PathVariable Long id, @Valid @RequestBody VitalSigns entity) {
        if (!vitalSignsRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        VitalSigns updatedEntity = vitalSignsRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!vitalSignsRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        vitalSignsRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
