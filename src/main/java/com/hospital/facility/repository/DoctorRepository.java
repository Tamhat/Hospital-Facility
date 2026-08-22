package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository {
    Doctor save(Doctor entity);
    Optional<Doctor> findById(Long id);
    List<Doctor> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
