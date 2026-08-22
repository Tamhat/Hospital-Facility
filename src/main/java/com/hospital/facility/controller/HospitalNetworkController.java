package com.hospital.facility.controller;

import com.hospital.facility.entity.HospitalNetwork;
import com.hospital.facility.repository.HospitalNetworkRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hospital-networks")
@RequiredArgsConstructor
public class HospitalNetworkController {

    private final HospitalNetworkRepository hospitalNetworkRepository;

    @GetMapping
    public ResponseEntity<List<HospitalNetwork>> getAll() {
        return ResponseEntity.ok(hospitalNetworkRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HospitalNetwork> getById(@PathVariable Long id) {
        return hospitalNetworkRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HospitalNetwork> create(@Valid @RequestBody HospitalNetwork entity) {
        HospitalNetwork savedEntity = hospitalNetworkRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HospitalNetwork> update(@PathVariable Long id, @Valid @RequestBody HospitalNetwork entity) {
        if (!hospitalNetworkRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        HospitalNetwork updatedEntity = hospitalNetworkRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!hospitalNetworkRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        hospitalNetworkRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
