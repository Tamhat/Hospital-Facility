package com.hospital.facility.repository;

import com.hospital.facility.entity.BedAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BedAssignmentRepository extends JpaRepository<BedAssignment, Long> {
}
