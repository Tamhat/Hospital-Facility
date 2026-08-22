package com.hospital.facility.repository;

import java.util.List;
import java.util.Optional;

public interface DocumentRepository {
    Document save(Document entity);
    Optional<Document> findById(Long id);
    List<Document> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
