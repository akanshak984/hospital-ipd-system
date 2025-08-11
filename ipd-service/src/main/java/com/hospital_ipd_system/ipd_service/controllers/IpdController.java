package com.hospital_ipd_system.ipd_service.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.hospital_ipd_system.ipd_service.entities.*;
import com.hospital_ipd_system.ipd_service.services.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class IpdController {

    private final AdmissionService admissionService;
    private final MedicineAssignmentService medicineService;
    private final DischargeService dischargeService;
    private final InvoiceService invoiceService;

    public IpdController(AdmissionService admissionService,
                         MedicineAssignmentService medicineService,
                         DischargeService dischargeService,
                         InvoiceService invoiceService) {
        this.admissionService = admissionService;
        this.medicineService = medicineService;
        this.dischargeService = dischargeService;
        this.invoiceService = invoiceService;
    }

    @PostMapping("/admissions")
    public ResponseEntity<Admission> addAdmission(@RequestBody Admission admission) throws JsonProcessingException {
        return ResponseEntity.ok(admissionService.addAdmission(admission));
    }

    @PostMapping("/medicines")
    public ResponseEntity<PrecriptionMedicine> assignMedicine(@RequestParam Long admissionId,
                                                              @RequestParam Long medicineId,
                                                              @RequestParam String dosage,
                                                              @RequestParam String frequency,
                                                              @RequestParam String duration) {
        return ResponseEntity.ok(medicineService.assignMedicine(admissionId, medicineId, dosage, frequency, duration));
    }

    @PostMapping("/discharge")
    public ResponseEntity<Invoice> dischargePatient(@RequestParam Long admissionId) throws JsonProcessingException {
        return ResponseEntity.ok(dischargeService.discharge(admissionId));
    }

    @GetMapping("/invoices/{admissionId}")
    public ResponseEntity<Invoice> getInvoice(@PathVariable Long admissionId) {
        return ResponseEntity.ok(invoiceService.getInvoiceByAdmission(admissionId));
    }
}
