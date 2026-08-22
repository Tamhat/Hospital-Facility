package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface InsuranceClaimRepository {
    InsuranceClaim save(InsuranceClaim entity);
    Optional<InsuranceClaim> findById(Long id);
    List<InsuranceClaim> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
