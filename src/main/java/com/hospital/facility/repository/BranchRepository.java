package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface BranchRepository {
    Branch save(Branch entity);
    Optional<Branch> findById(Long id);
    List<Branch> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
