package com.hospital.facility.repository;

import com.hospital.facility.entity.DischargeSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DischargeSummaryRepository extends JpaRepository<DischargeSummary, Long> {
}
