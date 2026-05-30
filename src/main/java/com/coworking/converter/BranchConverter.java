// converter/BranchConverter.java
package com.coworking.converter;

import com.coworking.dto.BranchDto;
import com.coworking.dto.RoomDto;
import com.coworking.model.Branch;
import com.coworking.model.Room;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class BranchConverter {

    public BranchDto toDto(Branch branch) {
        if (branch == null) return null;

        BranchDto dto = new BranchDto();
        dto.setId(branch.getId());
        dto.setName(branch.getName());
        dto.setAddress(branch.getAddress());
        dto.setPhone(branch.getPhone());
        dto.setDescription(branch.getDescription());

        if (branch.getRooms() != null) {
            dto.setRooms(branch.getRooms().stream()
                    .map(this::toRoomDto)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    private RoomDto toRoomDto(Room room) {
        if (room == null) return null;
        RoomDto dto = new RoomDto();
        dto.setId(room.getId());
        dto.setName(room.getName());
        dto.setCapacity(room.getCapacity());
        dto.setDescription(room.getDescription());
        dto.setPricePerHour(room.getPricePerHour());
        return dto;
    }
}