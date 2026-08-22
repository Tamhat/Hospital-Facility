package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface PharmacyOrderRepository {
    PharmacyOrder save(PharmacyOrder entity);
    Optional<PharmacyOrder> findById(Long id);
    List<PharmacyOrder> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
