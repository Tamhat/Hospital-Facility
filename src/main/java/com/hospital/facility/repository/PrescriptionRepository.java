package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface PrescriptionRepository {
    Prescription save(Prescription entity);
    Optional<Prescription> findById(Long id);
    List<Prescription> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
