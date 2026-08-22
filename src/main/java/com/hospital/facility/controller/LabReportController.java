package com.hospital.facility.controller;

import com.hospital.facility.entity.LabReport;
import com.hospital.facility.repository.LabReportRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lab-reports")
@RequiredArgsConstructor
public class LabReportController {

    private final LabReportRepository labReportRepository;

    @GetMapping
    public ResponseEntity<List<LabReport>> getAll() {
        return ResponseEntity.ok(labReportRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LabReport> getById(@PathVariable Long id) {
        return labReportRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<LabReport> create(@Valid @RequestBody LabReport entity) {
        LabReport savedEntity = labReportRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LabReport> update(@PathVariable Long id, @Valid @RequestBody LabReport entity) {
        if (!labReportRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        LabReport updatedEntity = labReportRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!labReportRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        labReportRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
