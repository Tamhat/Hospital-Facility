package com.hospital.facility.controller;

import com.hospital.facility.entity.DischargeSummary;
import com.hospital.facility.repository.DischargeSummaryRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/discharge-summarys")
@RequiredArgsConstructor
public class DischargeSummaryController {

    private final DischargeSummaryRepository dischargeSummaryRepository;

    @GetMapping
    public ResponseEntity<List<DischargeSummary>> getAll() {
        return ResponseEntity.ok(dischargeSummaryRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DischargeSummary> getById(@PathVariable Long id) {
        return dischargeSummaryRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DischargeSummary> create(@Valid @RequestBody DischargeSummary entity) {
        DischargeSummary savedEntity = dischargeSummaryRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DischargeSummary> update(@PathVariable Long id, @Valid @RequestBody DischargeSummary entity) {
        if (!dischargeSummaryRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        DischargeSummary updatedEntity = dischargeSummaryRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!dischargeSummaryRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        dischargeSummaryRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
