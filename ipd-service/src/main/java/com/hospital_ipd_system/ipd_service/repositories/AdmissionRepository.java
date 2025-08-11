package com.hospital_ipd_system.ipd_service.repositories;

import com.hospital_ipd_system.ipd_service.entities.Admission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdmissionRepository extends JpaRepository<Admission, Long> {
    List<Admission> findByRoomId(int roomId);
}
