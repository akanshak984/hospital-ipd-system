package com.hospital_ipd_system.room_service.services;

import com.hospital_ipd_system.room_service.controllers.Interable;
import com.hospital_ipd_system.room_service.entities.Room;
import com.hospital_ipd_system.room_service.repositories.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoomService {

    @Autowired
    RoomRepository roomRepository;

    public Room createRoom(Room room){
        return roomRepository.save(room);
    }

    public Room updateRoom(Room room){
        return roomRepository.save(room);
    }

    public Iterable<Room> getRooms() {
        return roomRepository.findAll();
    }

    public Optional<Room> getRoom(Long id) {
        return roomRepository.findById(id);
    }

    public void delete(Long id) {
        roomRepository.deleteById(id);
    }
}
