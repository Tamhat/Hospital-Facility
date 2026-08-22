package com.hospital.facility.controller;

import com.hospital.facility.entity.BedAssignment;
import com.hospital.facility.repository.BedAssignmentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bed-assignments")
@RequiredArgsConstructor
public class BedAssignmentController {

    private final BedAssignmentRepository bedAssignmentRepository;

    @GetMapping
    public ResponseEntity<List<BedAssignment>> getAll() {
        return ResponseEntity.ok(bedAssignmentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BedAssignment> getById(@PathVariable Long id) {
        return bedAssignmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BedAssignment> create(@Valid @RequestBody BedAssignment entity) {
        BedAssignment savedEntity = bedAssignmentRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BedAssignment> update(@PathVariable Long id, @Valid @RequestBody BedAssignment entity) {
        if (!bedAssignmentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        BedAssignment updatedEntity = bedAssignmentRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!bedAssignmentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        bedAssignmentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
