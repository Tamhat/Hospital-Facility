package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface HospitalRepository {
    Hospital save(Hospital entity);
    Optional<Hospital> findById(Long id);
    List<Hospital> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
