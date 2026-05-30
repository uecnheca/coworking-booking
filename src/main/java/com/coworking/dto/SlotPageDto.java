package com.coworking.dto;

import com.coworking.model.Room;
import com.coworking.model.TimeSlot;

import java.util.List;

public class SlotPageDto {
    private final Room room;
    private final List<TimeSlot> slots;

    public SlotPageDto(Room room, List<TimeSlot> slots) {
        this.room = room;
        this.slots = slots;
    }

    public Room getRoom() { return room; }
    public List<TimeSlot> getSlots() { return slots; }
}