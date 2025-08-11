package com.hospital_ipd_system.ipd_service.repositories;

import com.hospital_ipd_system.ipd_service.entities.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {}

