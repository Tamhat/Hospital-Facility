package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {
    Appointment save(Appointment entity);
    Optional<Appointment> findById(Long id);
    List<Appointment> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
