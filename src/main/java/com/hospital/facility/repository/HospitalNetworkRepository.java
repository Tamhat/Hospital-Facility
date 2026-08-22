package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface HospitalNetworkRepository {
    HospitalNetwork save(HospitalNetwork entity);
    Optional<HospitalNetwork> findById(Long id);
    List<HospitalNetwork> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
