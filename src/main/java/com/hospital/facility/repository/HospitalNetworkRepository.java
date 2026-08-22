package com.hospital.facility.repository;

import com.hospital.facility.entity.HospitalNetwork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalNetworkRepository extends JpaRepository<HospitalNetwork, Long> {
}
