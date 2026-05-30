package com.coworking.controller;

import com.coworking.dto.BookingDto;
import com.coworking.dto.UserDto;
import com.coworking.service.BookingService;
import com.coworking.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    private final UserService userService;
    private final BookingService bookingService;

    public ProfileController(UserService userService, BookingService bookingService) {
        this.userService = userService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public String getProfile(Model model) {
        UserDto user = userService.getCurrentUser();
        List<BookingDto> bookings = bookingService.getUserBookings(user.getId());

        model.addAttribute("user", user);
        model.addAttribute("bookings", bookings);

        return "profile";
    }
}