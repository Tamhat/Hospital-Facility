package com.hospital.facility.controller;

import com.hospital.facility.entity.LabOrder;
import com.hospital.facility.repository.LabOrderRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lab-orders")
@RequiredArgsConstructor
public class LabOrderController {

    private final LabOrderRepository labOrderRepository;

    @GetMapping
    public ResponseEntity<List<LabOrder>> getAll() {
        return ResponseEntity.ok(labOrderRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LabOrder> getById(@PathVariable Long id) {
        return labOrderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<LabOrder> create(@Valid @RequestBody LabOrder entity) {
        LabOrder savedEntity = labOrderRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LabOrder> update(@PathVariable Long id, @Valid @RequestBody LabOrder entity) {
        if (!labOrderRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        LabOrder updatedEntity = labOrderRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!labOrderRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        labOrderRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
