package com.coworking.service;

import com.coworking.dto.SlotPageDto;
import com.coworking.dto.TimeSlotDto;
import com.coworking.model.Room;
import com.coworking.model.TimeSlot;
import com.coworking.repository.RoomRepository;
import com.coworking.repository.TimeSlotRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TimeSlotService {

    private static final Logger log = LoggerFactory.getLogger(TimeSlotService.class);

    private final TimeSlotRepository timeSlotRepository;
    private final RoomRepository roomRepository;

    public TimeSlotService(TimeSlotRepository timeSlotRepository, RoomRepository roomRepository) {
        this.timeSlotRepository = timeSlotRepository;
        this.roomRepository = roomRepository;
    }

    private TimeSlotDto toDto(TimeSlot slot) {
        TimeSlotDto dto = new TimeSlotDto();
        dto.setId(slot.getId());
        dto.setDate(slot.getDate());
        dto.setStartTime(slot.getStartTime());
        dto.setEndTime(slot.getEndTime());
        dto.setIsAvailable(slot.getIsAvailable());

        if (slot.getRoom() != null) {
            dto.setRoomId(slot.getRoom().getId());
            dto.setRoomName(slot.getRoom().getName());
            if (slot.getRoom().getBranch() != null) {
                dto.setBranchName(slot.getRoom().getBranch().getName());
            }
        }

        return dto;
    }

    @Cacheable(value = "availableSlots", key = "#roomId + ':' + #date.toString()")
    public List<TimeSlotDto> getAvailableSlotsByRoomAndDate(Long roomId, LocalDate date) {
        return timeSlotRepository.findAvailableSlotsByRoomAndDate(roomId, date).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public SlotPageDto getSlotPageData(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Комната не найдена"));
        List<TimeSlot> slots = timeSlotRepository.findByRoomId(roomId);
        return new SlotPageDto(room, slots);
    }

    public TimeSlot getSlotByIdEntity(Long slotId) {
        return timeSlotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Слот не найден"));
    }

    @CacheEvict(value = "availableSlots", allEntries = true)
    @Transactional
    public void createTimeSlot(Long roomId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Комната не найдена"));

        TimeSlot slot = new TimeSlot();
        slot.setRoom(room);
        slot.setDate(date);
        slot.setStartTime(startTime);
        slot.setEndTime(endTime);
        slot.setIsAvailable(true);

        TimeSlot saved = timeSlotRepository.save(slot);
        log.info("Слот создан: id={}", saved.getId());
    }


    @CacheEvict(value = "availableSlots", allEntries = true)
    @Transactional
    public Long updateTimeSlot(Long slotId, LocalDate date, LocalTime startTime, LocalTime endTime, Boolean isAvailable) {
        TimeSlot slot = timeSlotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Слот не найден"));

        if (date != null) {
            if (date.isBefore(LocalDate.now())) {
                throw new RuntimeException("Нельзя изменять дату на прошедшую");
            }
            slot.setDate(date);
        }
        if (startTime != null && endTime != null) {
            if (!startTime.isBefore(endTime)) {
                throw new RuntimeException("Время начала должно быть раньше времени окончания");
            }
            slot.setStartTime(startTime);
            slot.setEndTime(endTime);
        } else if (startTime != null) {
            slot.setStartTime(startTime);
        } else if (endTime != null) {
            slot.setEndTime(endTime);
        }
        if (isAvailable != null) {
            slot.setIsAvailable(isAvailable);
        }

        timeSlotRepository.save(slot);
        log.info("Слот обновлён: id={}", slotId);

        return slot.getRoom().getId();
    }

    @CacheEvict(value = "availableSlots", allEntries = true)
    @Transactional
    public Long deleteTimeSlot(Long slotId) {
        TimeSlot slot = timeSlotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Слот не найден"));

        if (slot.getBooking() != null && slot.getBooking().getStatus() == com.coworking.model.BookingStatus.ACTIVE) {
            throw new RuntimeException("Нельзя удалить забронированный слот");
        }

        Long roomId = slot.getRoom().getId();
        timeSlotRepository.deleteById(slotId);
        log.info("Слот удалён: id={}", slotId);

        return roomId;
    }
}