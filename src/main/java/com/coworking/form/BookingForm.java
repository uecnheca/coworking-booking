package com.coworking.form;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookingForm {

    @NotNull(message = "ID слота обязателен")
    @Positive(message = "ID слота должен быть положительным числом")
    private Long slotId;

    public Long getSlotId() {
        return slotId;
    }

    public void setSlotId(Long slotId) {
        this.slotId = slotId;
    }
}