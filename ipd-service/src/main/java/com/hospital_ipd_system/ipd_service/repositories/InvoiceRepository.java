package com.hospital_ipd_system.ipd_service.repositories;

import com.hospital_ipd_system.ipd_service.entities.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Invoice findByAdmissionId(int admissionId);
}
