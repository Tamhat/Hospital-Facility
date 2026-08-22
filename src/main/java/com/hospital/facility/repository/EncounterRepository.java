package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface EncounterRepository {
    Encounter save(Encounter entity);
    Optional<Encounter> findById(Long id);
    List<Encounter> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
