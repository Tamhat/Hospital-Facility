package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface BedAssignmentRepository {
    BedAssignment save(BedAssignment entity);
    Optional<BedAssignment> findById(Long id);
    List<BedAssignment> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
