package com.hospital.facility.repository;

import com.hospital.facility.entity.PharmacyOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PharmacyOrderRepository extends JpaRepository<PharmacyOrder, Long> {
}
