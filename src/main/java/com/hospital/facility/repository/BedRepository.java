package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface BedRepository {
    Bed save(Bed entity);
    Optional<Bed> findById(Long id);
    List<Bed> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
