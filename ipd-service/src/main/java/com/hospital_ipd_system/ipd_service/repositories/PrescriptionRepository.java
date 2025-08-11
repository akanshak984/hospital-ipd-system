package com.hospital_ipd_system.ipd_service.repositories;

import com.hospital_ipd_system.ipd_service.entities.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    Prescription findByAdmissionId(int admissionId);
}
