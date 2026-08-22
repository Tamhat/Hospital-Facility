package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface LabOrderRepository {
    LabOrder save(LabOrder entity);
    Optional<LabOrder> findById(Long id);
    List<LabOrder> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
