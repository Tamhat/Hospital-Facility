package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface InsurancePolicyRepository {
    InsurancePolicy save(InsurancePolicy entity);
    Optional<InsurancePolicy> findById(String id);
    List<InsurancePolicy> findAll();
    void deleteById(String id);
    boolean existsById(String id);
    long count();
}
