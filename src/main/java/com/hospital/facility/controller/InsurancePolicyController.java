package com.hospital.facility.controller;

import com.hospital.facility.entity.InsurancePolicy;
import com.hospital.facility.repository.InsurancePolicyRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/insurance-policys")
@RequiredArgsConstructor
public class InsurancePolicyController {

    private final InsurancePolicyRepository insurancePolicyRepository;

    @GetMapping
    public ResponseEntity<List<InsurancePolicy>> getAll() {
        return ResponseEntity.ok(insurancePolicyRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsurancePolicy> getById(@PathVariable String id) {
        return insurancePolicyRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<InsurancePolicy> create(@Valid @RequestBody InsurancePolicy entity) {
        InsurancePolicy savedEntity = insurancePolicyRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InsurancePolicy> update(@PathVariable String id, @Valid @RequestBody InsurancePolicy entity) {
        if (!insurancePolicyRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        InsurancePolicy updatedEntity = insurancePolicyRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!insurancePolicyRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        insurancePolicyRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
