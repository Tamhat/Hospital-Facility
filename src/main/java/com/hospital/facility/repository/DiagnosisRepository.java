package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface DiagnosisRepository {
    Diagnosis save(Diagnosis entity);
    Optional<Diagnosis> findById(Long id);
    List<Diagnosis> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
