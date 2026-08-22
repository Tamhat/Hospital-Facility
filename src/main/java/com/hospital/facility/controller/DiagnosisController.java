package com.hospital.facility.controller;

import com.hospital.facility.entity.Diagnosis;
import com.hospital.facility.repository.DiagnosisRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/diagnosiss")
@RequiredArgsConstructor
public class DiagnosisController {

    private final DiagnosisRepository diagnosisRepository;

    @GetMapping
    public ResponseEntity<List<Diagnosis>> getAll() {
        return ResponseEntity.ok(diagnosisRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Diagnosis> getById(@PathVariable Long id) {
        return diagnosisRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Diagnosis> create(@Valid @RequestBody Diagnosis entity) {
        Diagnosis savedEntity = diagnosisRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Diagnosis> update(@PathVariable Long id, @Valid @RequestBody Diagnosis entity) {
        if (!diagnosisRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Diagnosis updatedEntity = diagnosisRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!diagnosisRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        diagnosisRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
