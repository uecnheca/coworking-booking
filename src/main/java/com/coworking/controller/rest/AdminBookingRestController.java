package com.coworking.controller.rest;

import com.coworking.dto.BookingDto;
import com.coworking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/bookings")
@Tag(name = "Admin Bookings API", description = "API для администратора")
public class AdminBookingRestController {

    private final BookingService bookingService;

    public AdminBookingRestController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    @Operation(summary = "Получить все бронирования с сортировкой по филиалам")
    public ResponseEntity<List<BookingDto>> getAllBookingsSorted() {
        return ResponseEntity.ok(bookingService.getAllBookingsSorted());
    }
}