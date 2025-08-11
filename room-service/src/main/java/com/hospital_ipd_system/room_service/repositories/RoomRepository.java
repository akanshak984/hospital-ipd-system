package com.hospital_ipd_system.room_service.repositories;

import com.hospital_ipd_system.room_service.entities.Room;
import org.springframework.data.repository.CrudRepository;

public interface RoomRepository extends CrudRepository<Room, Long> {
}
