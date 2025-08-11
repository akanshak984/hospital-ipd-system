package com.hospital_ipd_system.room_service.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String roomNumber;
    private int chargesPerDay;

    @Column(nullable = false)
    private Boolean available = true;

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getChargesPerDay() {
        return chargesPerDay;
    }

    public void setChargesPerDay(int chargesPerDay) {
        this.chargesPerDay = chargesPerDay;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
}
