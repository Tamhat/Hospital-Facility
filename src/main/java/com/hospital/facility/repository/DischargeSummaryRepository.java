package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface DischargeSummaryRepository {
    DischargeSummary save(DischargeSummary entity);
    Optional<DischargeSummary> findById(Long id);
    List<DischargeSummary> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
