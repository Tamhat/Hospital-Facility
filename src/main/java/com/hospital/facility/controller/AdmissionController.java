package com.hospital.facility.controller;

import com.hospital.facility.entity.Admission;
import com.hospital.facility.repository.AdmissionRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admissions")
@RequiredArgsConstructor
public class AdmissionController {

    private final AdmissionRepository admissionRepository;

    @GetMapping
    public ResponseEntity<List<Admission>> getAll() {
        return ResponseEntity.ok(admissionRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Admission> getById(@PathVariable Long id) {
        return admissionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Admission> create(@Valid @RequestBody Admission entity) {
        Admission savedEntity = admissionRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Admission> update(@PathVariable Long id, @Valid @RequestBody Admission entity) {
        if (!admissionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Admission updatedEntity = admissionRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!admissionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        admissionRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
