package com.hilton.hotel.service;

import com.hilton.hotel.domain.Room;
import com.hilton.hotel.dto.request.RoomRequest;
import com.hilton.hotel.dto.request.RoomUpdateRequest;
import com.hilton.hotel.dto.response.RoomResponse;
import com.hilton.hotel.exception.DuplicateResourceException;
import com.hilton.hotel.exception.ResourceNotFoundException;
import com.hilton.hotel.exception.RoomNotFoundException;
import com.hilton.hotel.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Slf4j
public class RoomService {

    private final RoomRepository roomRepository;

    @Transactional(readOnly = true)
    public List<Room> getAllRooms() {
        return roomRepository.findAll();

    }
    @Transactional(readOnly = true)
    public RoomResponse getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException(id));

        return RoomResponse.from(room);
    }

    @Transactional(readOnly = true)
    public RoomResponse getRoomByNumber(String roomNumber) {
        Room room = roomRepository.findByRoomNumber(roomNumber)
                .orElseThrow(() -> new RoomNotFoundException(roomNumber));

        return RoomResponse.from(room);
    }

    @Transactional
    public RoomResponse createRoom(RoomRequest request) {
        if (roomRepository.existsByRoomNumber(request.  getRoomNumber())) {
            throw new DuplicateResourceException("Room with number " + request.getRoomNumber() + " already exists");
        }

        Room room = Room.builder()
                .roomNumber(request.getRoomNumber())
                .type(request.getType())
                .pricePerNight(request.getPricePerNight())
                .capacity(request.getCapacity())
                .description(request.getDescription())
                .status(request.getStatus())
                .createdAt(java.time.LocalDateTime.now())
                .build();

        Room savedRoom = roomRepository.save(room);
        return RoomResponse.from(savedRoom);
    }

    @Transactional
    public Room updateRoom(Long id, RoomRequest request) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Room not found with id: " + id));

        room.setRoomNumber(request.getRoomNumber());
        room.setCapacity(request.getCapacity());
        room.setType(request.getType());
        room.setDescription(request.getDescription());

        return roomRepository.save(room);

    }







}