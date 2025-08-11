package com.hospital_ipd_system.ipd_service.repositories;

import com.hospital_ipd_system.ipd_service.entities.PrecriptionMedicine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionMedicineRepository extends JpaRepository<PrecriptionMedicine, Long> {
    List<PrecriptionMedicine> findByPrescriptionId(int prescriptionId);
}
