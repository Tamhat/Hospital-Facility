package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface NotificationRepository {
    Notification save(Notification entity);
    Optional<Notification> findById(Long id);
    List<Notification> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
