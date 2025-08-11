package com.hospital_ipd_system.ipd_service.services;

import com.hospital_ipd_system.ipd_service.entities.Medicine;
import com.hospital_ipd_system.ipd_service.entities.PrecriptionMedicine;
import com.hospital_ipd_system.ipd_service.entities.Prescription;
import com.hospital_ipd_system.ipd_service.repositories.MedicineRepository;
import com.hospital_ipd_system.ipd_service.repositories.PrescriptionMedicineRepository;
import com.hospital_ipd_system.ipd_service.repositories.PrescriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MedicineAssignmentService {

    private final PrescriptionRepository prescriptionRepo;
    private final PrescriptionMedicineRepository prescriptionMedicineRepo;
    private final MedicineRepository medicineRepo;

    public MedicineAssignmentService(PrescriptionRepository prescriptionRepo,
                                     PrescriptionMedicineRepository prescriptionMedicineRepo,
                                     MedicineRepository medicineRepo) {
        this.prescriptionRepo = prescriptionRepo;
        this.prescriptionMedicineRepo = prescriptionMedicineRepo;
        this.medicineRepo = medicineRepo;
    }

    @Transactional
    public PrecriptionMedicine assignMedicine(Long admissionId, Long medicineId, String dosage, String frequency, String duration) {
        Prescription prescription = prescriptionRepo.findByAdmissionId(admissionId.intValue());
        if (prescription == null) throw new RuntimeException("Prescription not found");

        Medicine medicine = medicineRepo.findById(medicineId).orElseThrow(() -> new RuntimeException("Medicine not found"));

        PrecriptionMedicine pm = new PrecriptionMedicine();
        pm.setPrescriptionId(prescription.getId().intValue());
        pm.setMedicineId(medicine.getId().intValue());
        pm.setDosage(dosage);
        pm.setFrequency(frequency);
        pm.setDuration(duration);
        pm.setCost(medicine.getCost());

        return prescriptionMedicineRepo.save(pm);
    }
}
