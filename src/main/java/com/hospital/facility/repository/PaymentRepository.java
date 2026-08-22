package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository {
    Payment save(Payment entity);
    Optional<Payment> findById(Long id);
    List<Payment> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
