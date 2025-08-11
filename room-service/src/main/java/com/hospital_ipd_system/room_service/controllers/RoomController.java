package com.hospital_ipd_system.room_service.controllers;

import com.hospital_ipd_system.room_service.entities.Room;
import com.hospital_ipd_system.room_service.services.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    @Autowired
    RoomService roomService;

    @GetMapping
    Iterable<Room> getRooms(){
        return  roomService.getRooms();
    }

    @PostMapping
    Room createRoom(@RequestBody Room room){
        return roomService.createRoom(room);
    }

    @GetMapping("/{id}")
    Optional<Room>  getRoom(@PathVariable Long id){
        return roomService.getRoom(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRoom(@PathVariable Long id, @RequestBody Room updatedRoom){
        Optional<Room> optionalRoom = roomService.getRoom(id);

        if (optionalRoom.isPresent()) {
            Room room = optionalRoom.get();
            room.setRoomNumber(updatedRoom.getRoomNumber());
            room.setChargesPerDay(updatedRoom.getChargesPerDay());
            room.setAvailable(updatedRoom.getAvailable());
            return ResponseEntity.ok(roomService.updateRoom(room));
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Room with ID " + id + " not found.");
        }
    }

    @DeleteMapping("/{id}")
    public void deleteRoom(@PathVariable Long id){
        roomService.delete(id);
    }

    @PatchMapping("/{id}/allocate")
    public ResponseEntity<?> markOccupied(@PathVariable Long id) {
        Optional<Room> optionalRoom = roomService.getRoom(id);

        if (optionalRoom.isPresent()) {
            Room room = optionalRoom.get();
            room.setAvailable(false);
            Room updatedRoom = roomService.updateRoom(room);
            return ResponseEntity.ok(updatedRoom);
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Room with ID " + id + " not found.");
        }
    }

    @PatchMapping("/{id}/deallocate")
    public ResponseEntity<?> markAvailable(@PathVariable Long id) {
        Optional<Room> optionalRoom = roomService.getRoom(id);

        if (optionalRoom.isPresent()) {
            Room room = optionalRoom.get();
            room.setAvailable(true);
            Room updatedRoom = roomService.updateRoom(room);
            return ResponseEntity.ok(updatedRoom);
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Room with ID " + id + " not found.");
        }
    }
}
