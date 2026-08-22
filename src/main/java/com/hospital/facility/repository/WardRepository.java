package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface WardRepository {
    Ward save(Ward entity);
    Optional<Ward> findById(Long id);
    List<Ward> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
