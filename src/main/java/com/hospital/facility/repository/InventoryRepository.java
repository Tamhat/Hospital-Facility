package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface InventoryRepository {
    Inventory save(Inventory entity);
    Optional<Inventory> findById(Long id);
    List<Inventory> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
