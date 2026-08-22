package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface MedicineRepository {
    Medicine save(Medicine entity);
    Optional<Medicine> findById(Long id);
    List<Medicine> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
