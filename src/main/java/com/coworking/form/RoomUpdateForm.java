package com.coworking.form;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class RoomUpdateForm extends RoomForm {

    @NotNull(message = "ID комнаты обязателен")
    @Positive(message = "ID должен быть положительным")
    private Long id;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}