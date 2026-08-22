package com.hospital.facility.controller;

import com.hospital.facility.entity.PharmacyOrder;
import com.hospital.facility.repository.PharmacyOrderRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pharmacy-orders")
@RequiredArgsConstructor
public class PharmacyOrderController {

    private final PharmacyOrderRepository pharmacyOrderRepository;

    @GetMapping
    public ResponseEntity<List<PharmacyOrder>> getAll() {
        return ResponseEntity.ok(pharmacyOrderRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PharmacyOrder> getById(@PathVariable Long id) {
        return pharmacyOrderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PharmacyOrder> create(@Valid @RequestBody PharmacyOrder entity) {
        PharmacyOrder savedEntity = pharmacyOrderRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PharmacyOrder> update(@PathVariable Long id, @Valid @RequestBody PharmacyOrder entity) {
        if (!pharmacyOrderRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        PharmacyOrder updatedEntity = pharmacyOrderRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!pharmacyOrderRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pharmacyOrderRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
