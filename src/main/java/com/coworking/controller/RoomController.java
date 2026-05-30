package com.coworking.controller;

import com.coworking.dto.RoomDto;
import com.coworking.service.CurrencyService;
import com.coworking.service.RoomService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomService;
    private final CurrencyService currencyService;

    public RoomController(RoomService roomService, CurrencyService currencyService) {
        this.roomService = roomService;
        this.currencyService = currencyService;
    }

    @GetMapping("/{id}")
    public String getRoomPage(@PathVariable Long id, Model model) {
        RoomDto room = roomService.getRoomById(id);

        BigDecimal priceUsd = BigDecimal.ZERO;
        if (currencyService != null) {
            priceUsd = currencyService.convertRubToUsd(room.getPricePerHour());
        }

        model.addAttribute("room", room);
        model.addAttribute("priceUsd", priceUsd);

        return "room-detail";
    }
}