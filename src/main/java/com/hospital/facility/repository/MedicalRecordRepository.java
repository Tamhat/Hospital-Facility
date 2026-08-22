package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface MedicalRecordRepository {
    MedicalRecord save(MedicalRecord entity);
    Optional<MedicalRecord> findById(Long id);
    List<MedicalRecord> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
