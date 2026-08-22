package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface VitalSignsRepository {
    VitalSigns save(VitalSigns entity);
    Optional<VitalSigns> findById(Long id);
    List<VitalSigns> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
