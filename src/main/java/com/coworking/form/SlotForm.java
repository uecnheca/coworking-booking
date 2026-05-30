package com.coworking.form;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalTime;

public class SlotForm {

    @NotNull(message = "ID комнаты обязателен")
    private Long roomId;

    @NotNull(message = "Дата обязательна")
    @FutureOrPresent(message = "Дата не может быть в прошлом")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    @NotNull(message = "Время начала обязательно")
    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime startTime;

    @NotNull(message = "Время окончания обязательно")
    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime endTime;

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    @AssertTrue(message = "Время начала должно быть раньше времени окончания")
    public boolean isStartTimeBeforeEndTime() {
        if (startTime == null || endTime == null) {
            return true;
        }
        return startTime.isBefore(endTime);
    }

    @AssertTrue(message = "Минимальная длительность слота - 30 минут")
    public boolean isMinDuration() {
        if (startTime == null || endTime == null) {
            return true;
        }
        long minutes = java.time.Duration.between(startTime, endTime).toMinutes();
        return minutes >= 30;
    }

    @AssertTrue(message = "Максимальная длительность слота - 4 часа")
    public boolean isMaxDuration() {
        if (startTime == null || endTime == null) {
            return true;
        }
        long minutes = java.time.Duration.between(startTime, endTime).toMinutes();
        return minutes <= 240;
    }
}