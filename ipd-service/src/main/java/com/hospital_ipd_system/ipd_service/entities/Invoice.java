package com.hospital_ipd_system.ipd_service.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "invoices")
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int admissionId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getAdmissionId() {
        return admissionId;
    }

    public void setAdmissionId(int admissionId) {
        this.admissionId = admissionId;
    }

    public int getTotalRoomCharges() {
        return totalRoomCharges;
    }

    public void setTotalRoomCharges(int totalRoomCharges) {
        this.totalRoomCharges = totalRoomCharges;
    }

    public int getTotalMedicineCost() {
        return totalMedicineCost;
    }

    public void setTotalMedicineCost(int totalMedicineCost) {
        this.totalMedicineCost = totalMedicineCost;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(int totalCost) {
        this.totalCost = totalCost;
    }

    private int totalRoomCharges;
    private int totalMedicineCost;
    private int totalCost;
}
