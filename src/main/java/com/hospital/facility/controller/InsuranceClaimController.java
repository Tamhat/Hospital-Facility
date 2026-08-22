package com.hospital.facility.controller;

import com.hospital.facility.entity.InsuranceClaim;
import com.hospital.facility.repository.InsuranceClaimRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/insurance-claims")
@RequiredArgsConstructor
public class InsuranceClaimController {

    private final InsuranceClaimRepository insuranceClaimRepository;

    @GetMapping
    public ResponseEntity<List<InsuranceClaim>> getAll() {
        return ResponseEntity.ok(insuranceClaimRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsuranceClaim> getById(@PathVariable Long id) {
        return insuranceClaimRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<InsuranceClaim> create(@Valid @RequestBody InsuranceClaim entity) {
        InsuranceClaim savedEntity = insuranceClaimRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InsuranceClaim> update(@PathVariable Long id, @Valid @RequestBody InsuranceClaim entity) {
        if (!insuranceClaimRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        InsuranceClaim updatedEntity = insuranceClaimRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!insuranceClaimRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        insuranceClaimRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
