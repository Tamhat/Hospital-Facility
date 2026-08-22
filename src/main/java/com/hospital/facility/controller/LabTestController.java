package com.hospital.facility.controller;

import com.hospital.facility.entity.LabTest;
import com.hospital.facility.repository.LabTestRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lab-tests")
@RequiredArgsConstructor
public class LabTestController {

    private final LabTestRepository labTestRepository;

    @GetMapping
    public ResponseEntity<List<LabTest>> getAll() {
        return ResponseEntity.ok(labTestRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LabTest> getById(@PathVariable Long id) {
        return labTestRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<LabTest> create(@Valid @RequestBody LabTest entity) {
        LabTest savedEntity = labTestRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LabTest> update(@PathVariable Long id, @Valid @RequestBody LabTest entity) {
        if (!labTestRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        LabTest updatedEntity = labTestRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!labTestRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        labTestRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
