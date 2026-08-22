package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface AdmissionRepository {
    Admission save(Admission entity);
    Optional<Admission> findById(Long id);
    List<Admission> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
