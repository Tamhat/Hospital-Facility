package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface PatientRepository {
    Patient save(Patient entity);
    Optional<Patient> findById(Long id);
    List<Patient> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
