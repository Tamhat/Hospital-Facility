package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface LabReportRepository {
    LabReport save(LabReport entity);
    Optional<LabReport> findById(Long id);
    List<LabReport> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
