package com.coworking.dto;

import java.math.BigDecimal;
import java.util.List;

public class RoomDto {
    private Long id;
    private String name;
    private Integer capacity;
    private String description;
    private BigDecimal pricePerHour;
    private BranchDto branch;
    private List<TimeSlotDto> timeSlots;

    public RoomDto() {}

    public RoomDto(Long id, String name, Integer capacity, String description, BigDecimal pricePerHour) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.description = description;
        this.pricePerHour = pricePerHour;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public BranchDto getBranch() {
        return branch;
    }

    public void setBranch(BranchDto branch) {
        this.branch = branch;
    }

    public List<TimeSlotDto> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlotDto> timeSlots) {
        this.timeSlots = timeSlots;
    }
}