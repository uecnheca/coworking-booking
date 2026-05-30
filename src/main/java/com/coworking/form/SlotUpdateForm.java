package com.coworking.form;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class SlotUpdateForm extends SlotForm {

    @NotNull(message = "ID слота обязателен")
    @Positive(message = "ID должен быть положительным")
    private Long slotId;

    @NotNull(message = "Статус доступности обязателен")
    private Boolean isAvailable;

    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; }
}