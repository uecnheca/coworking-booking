package com.coworking.controller.rest;

import com.coworking.dto.TimeSlotDto;
import com.coworking.service.TimeSlotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/timeslots")
@Tag(name = "TimeSlot API", description = "Доступные временные слоты")
public class TimeSlotRestController {

    private static final Logger log = LoggerFactory.getLogger(TimeSlotRestController.class);
    private final TimeSlotService timeSlotService;

    public TimeSlotRestController(TimeSlotService timeSlotService) {
        this.timeSlotService = timeSlotService;
    }

    @GetMapping("/available")
    @Operation(summary = "Получить доступные слоты для комнаты на дату")
    public ResponseEntity<List<TimeSlotDto>> getAvailableSlots(
            @Parameter(description = "ID комнаты") @RequestParam Long roomId,
            @Parameter(description = "Дата в формате yyyy-MM-dd")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        log.info("Запрос слотов: roomId={}, date={}", roomId, date);
        List<TimeSlotDto> slots = timeSlotService.getAvailableSlotsByRoomAndDate(roomId, date);
        log.info("Найдено слотов: {}", slots.size());
        return ResponseEntity.ok(slots);
    }
}