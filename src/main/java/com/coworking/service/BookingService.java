package com.coworking.service;

import com.coworking.dto.BookingDto;
import com.coworking.model.*;
import com.coworking.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingService.class);

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final TimeSlotRepository timeSlotRepository;

    public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository,
                          TimeSlotRepository timeSlotRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.timeSlotRepository = timeSlotRepository;
    }

    private BookingDto toDto(Booking booking) {
        BookingDto dto = new BookingDto();
        dto.setId(booking.getId());
        dto.setStatus(booking.getStatus().name());
        dto.setCreatedAt(booking.getCreatedAt());

        User user = booking.getUser();
        if (user != null) {
            dto.setUserId(user.getId());
            dto.setUserFullName(user.getFirstName() + " " + user.getLastName());
            dto.setUserEmail(user.getEmail());
        }

        TimeSlot slot = booking.getTimeSlot();
        if (slot != null) {
            dto.setTimeSlotId(slot.getId());
            dto.setDate(slot.getDate().format(DATE_FORMATTER));
            dto.setStartTime(slot.getStartTime().format(TIME_FORMATTER));
            dto.setEndTime(slot.getEndTime().format(TIME_FORMATTER));

            if (slot.getRoom() != null) {
                dto.setRoomName(slot.getRoom().getName());
                if (slot.getRoom().getBranch() != null) {
                    dto.setBranchName(slot.getRoom().getBranch().getName());
                }
            }
        }

        return dto;
    }

    @Transactional
    public void createBooking(Long userId, Long slotId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        TimeSlot slot = timeSlotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Слот не найден"));

        if (!slot.getIsAvailable()) {
            throw new RuntimeException("Слот уже занят");
        }

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setTimeSlot(slot);
        booking.setStatus(BookingStatus.ACTIVE);
        booking.setCreatedAt(LocalDateTime.now());

        slot.setIsAvailable(false);

        bookingRepository.save(booking);
        timeSlotRepository.save(slot);

        log.info("Бронирование создано: пользователь {}, слот {}", userId, slotId);
    }

    @Transactional
    public void cancelBooking(Long bookingId, Long userId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Бронирование не найдено"));

        if (!booking.getUser().getId().equals(userId)) {
            throw new RuntimeException("Нельзя отменить чужое бронирование");
        }

        booking.setStatus(BookingStatus.CANCELLED);

        TimeSlot slot = booking.getTimeSlot();
        slot.setIsAvailable(true);

        bookingRepository.save(booking);
        timeSlotRepository.save(slot);

        log.info("Бронирование отменено: {}", bookingId);
    }

    public List<BookingDto> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<BookingDto> getAllBookingsSorted() {
        return bookingRepository.findAllSortedByBranchRoomTime().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}