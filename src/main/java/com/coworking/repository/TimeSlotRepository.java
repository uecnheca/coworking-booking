package com.coworking.repository;

import com.coworking.model.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findByRoomId(Long roomId);

    @Query("SELECT ts FROM TimeSlot ts WHERE ts.room.id = :roomId AND ts.date = :date AND ts.isAvailable = true " +
            "AND ts.id NOT IN (SELECT b.timeSlot.id FROM Booking b WHERE b.status = 'ACTIVE')")
    List<TimeSlot> findAvailableSlotsByRoomAndDate(@Param("roomId") Long roomId, @Param("date") LocalDate date);
}