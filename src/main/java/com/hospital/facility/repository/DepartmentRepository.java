package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface DepartmentRepository {
    Department save(Department entity);
    Optional<Department> findById(Long id);
    List<Department> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
