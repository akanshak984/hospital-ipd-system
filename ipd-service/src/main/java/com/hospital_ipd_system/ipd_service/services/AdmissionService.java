package com.hospital_ipd_system.ipd_service.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.hospital_ipd_system.ipd_service.entities.Admission;
import com.hospital_ipd_system.ipd_service.entities.Prescription;
import com.hospital_ipd_system.ipd_service.repositories.AdmissionRepository;
import com.hospital_ipd_system.ipd_service.repositories.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AdmissionService {

    private final AdmissionRepository admissionRepo;
    private final PrescriptionRepository prescriptionRepo;

    @Autowired
    private RoomService roomService;

    public AdmissionService(AdmissionRepository admissionRepo, PrescriptionRepository prescriptionRepo) {
        this.admissionRepo = admissionRepo;
        this.prescriptionRepo = prescriptionRepo;
    }

    public Admission addAdmission(Admission admission) throws JsonProcessingException {
        // Raise error if the room is unavailable i.e available is already False

        admission.setRoomId(admission.getRoomId());
        admission.setPatientId(admission.getPatientId());
        admission.setAdmissionDate(new Date());

        roomService.allocateRoom(admission.getRoomId());
        Admission saved = admissionRepo.save(admission);

        // Create empty prescription for this admission
        Prescription p = new Prescription();
        p.setAdmissionId(saved.getId().intValue());
        prescriptionRepo.save(p);

        return saved;
    }

    public Admission getAdmission(Long id) {
        return admissionRepo.findById(id).orElseThrow(() -> new RuntimeException("Admission not found"));
    }
}
