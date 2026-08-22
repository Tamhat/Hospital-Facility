package com.hospital.facility.controller;

import com.hospital.facility.entity.Bill;
import com.hospital.facility.repository.BillRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
@RequiredArgsConstructor
public class BillController {

    private final BillRepository billRepository;

    @GetMapping
    public ResponseEntity<List<Bill>> getAll() {
        return ResponseEntity.ok(billRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bill> getById(@PathVariable Long id) {
        return billRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Bill> create(@Valid @RequestBody Bill entity) {
        Bill savedEntity = billRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bill> update(@PathVariable Long id, @Valid @RequestBody Bill entity) {
        if (!billRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Bill updatedEntity = billRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!billRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        billRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
