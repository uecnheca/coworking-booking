package com.coworking.form;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class RoomForm {

    @NotBlank(message = "Название комнаты обязательно")
    @Size(min = 2, max = 100, message = "Название должно быть от 2 до 100 символов")
    private String name;

    @NotNull(message = "Вместимость обязательна")
    @Min(value = 1, message = "Вместимость не может быть меньше 1")
    @Max(value = 500, message = "Вместимость не может быть больше 500")
    private Integer capacity;

    @Size(max = 1000, message = "Описание не может быть длиннее 1000 символов")
    private String description;

    @NotNull(message = "Цена за час обязательна")
    @DecimalMin(value = "0.01", message = "Цена должна быть больше 0")
    @DecimalMax(value = "10000.00", message = "Цена не может быть больше 10000")
    private BigDecimal pricePerHour;

    @NotNull(message = "Необходимо выбрать филиал")
    @Positive(message = "ID филиала должен быть положительным")
    private Long branchId;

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

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }
}