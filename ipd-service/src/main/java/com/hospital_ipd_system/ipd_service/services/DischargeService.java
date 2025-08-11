package com.hospital_ipd_system.ipd_service.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.hospital_ipd_system.ipd_service.entities.Admission;
import com.hospital_ipd_system.ipd_service.entities.Invoice;
import com.hospital_ipd_system.ipd_service.entities.PrecriptionMedicine;
import com.hospital_ipd_system.ipd_service.entities.Prescription;
import com.hospital_ipd_system.ipd_service.repositories.InvoiceRepository;
import com.hospital_ipd_system.ipd_service.repositories.PrescriptionMedicineRepository;
import com.hospital_ipd_system.ipd_service.repositories.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class DischargeService {

    private final AdmissionService admissionService;
    private final InvoiceRepository invoiceRepo;
    private final PrescriptionRepository prescriptionRepo;
    private final PrescriptionMedicineRepository prescriptionMedicineRepo;

    @Autowired
    private RoomService roomService;

    public DischargeService(AdmissionService admissionService,
                            InvoiceRepository invoiceRepo,
                            PrescriptionRepository prescriptionRepo,
                            PrescriptionMedicineRepository prescriptionMedicineRepo) {
        this.admissionService = admissionService;
        this.invoiceRepo = invoiceRepo;
        this.prescriptionRepo = prescriptionRepo;
        this.prescriptionMedicineRepo = prescriptionMedicineRepo;
    }

    @Transactional
    public Invoice discharge(Long admissionId) throws JsonProcessingException {
        Admission admission = admissionService.getAdmission(admissionId);
        admission.setDischargeDate(new Date());
        int roomId = admission.getRoomId();
        int roomCharges = roomService.GetRoomCharges(roomId);

        // Room charges calculation
        long diffInM = admission.getDischargeDate().getTime() - admission.getAdmissionDate().getTime();
        int days = (int) (diffInM / (1000 * 60 * 60 * 24));
        int totalRoomCharges = days * roomCharges;

        // Medicine cost calculation
        Prescription prescription = prescriptionRepo.findByAdmissionId(admissionId.intValue());
        List<PrecriptionMedicine> meds = prescriptionMedicineRepo.findByPrescriptionId(prescription.getId().intValue());
        int totalMedicineCost = meds.stream().mapToInt(PrecriptionMedicine::getCost).sum();

        Invoice invoice = new Invoice();
        invoice.setAdmissionId(admissionId.intValue());
        invoice.setTotalRoomCharges(totalRoomCharges);
        invoice.setTotalMedicineCost(totalMedicineCost);
        invoice.setTotalCost(totalRoomCharges + totalMedicineCost);

        // Deallocate room
        roomService.deallocateRoom(roomId);

        return invoiceRepo.save(invoice);
    }
}
