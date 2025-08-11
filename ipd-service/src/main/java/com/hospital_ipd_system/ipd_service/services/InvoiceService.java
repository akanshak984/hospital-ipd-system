package com.hospital_ipd_system.ipd_service.services;

import com.hospital_ipd_system.ipd_service.entities.Invoice;
import com.hospital_ipd_system.ipd_service.repositories.InvoiceRepository;
import org.springframework.stereotype.Service;

@Service
public class InvoiceService {
    private final InvoiceRepository invoiceRepo;

    public InvoiceService(InvoiceRepository invoiceRepo) {
        this.invoiceRepo = invoiceRepo;
    }

    public Invoice getInvoiceByAdmission(Long admissionId) {
        return invoiceRepo.findByAdmissionId(admissionId.intValue());
    }
}
