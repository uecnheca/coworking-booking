package com.coworking.service;

import com.coworking.dto.RoomDto;
import com.coworking.model.Branch;
import com.coworking.model.Room;
import com.coworking.repository.BranchRepository;
import com.coworking.repository.RoomRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class RoomService {

    private static final Logger log = LoggerFactory.getLogger(RoomService.class);

    private final RoomRepository roomRepository;
    private final BranchRepository branchRepository;

    public RoomService(RoomRepository roomRepository, BranchRepository branchRepository) {
        this.roomRepository = roomRepository;
        this.branchRepository = branchRepository;
    }

    private RoomDto toDto(Room room) {
        RoomDto dto = new RoomDto();
        dto.setId(room.getId());
        dto.setName(room.getName());
        dto.setCapacity(room.getCapacity());
        dto.setDescription(room.getDescription());
        dto.setPricePerHour(room.getPricePerHour());
        return dto;
    }

    // Для AdminController — Entity нужен для отображения с branch
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public RoomDto getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Комната не найдена"));
        return toDto(room);
    }

    public void createRoom(String name, Integer capacity, String description, Double pricePerHour, Long branchId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new RuntimeException("Филиал не найден"));

        Room room = new Room();
        room.setName(name);
        room.setCapacity(capacity);
        room.setDescription(description);
        room.setPricePerHour(BigDecimal.valueOf(pricePerHour));
        room.setBranch(branch);

        roomRepository.save(room);
        log.info("Комната создана: {}", name);
    }

    public void updateRoom(Long id, String name, Integer capacity, String description, Double pricePerHour, Long branchId) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Комната не найдена"));

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new RuntimeException("Филиал не найден"));

        room.setName(name);
        room.setCapacity(capacity);
        room.setDescription(description);
        room.setPricePerHour(BigDecimal.valueOf(pricePerHour));
        room.setBranch(branch);

        roomRepository.save(room);
        log.info("Комната обновлена: {}", id);
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
        log.info("Комната удалена: {}", id);
    }
}