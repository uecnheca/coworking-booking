package com.coworking.controller;

import com.coworking.dto.UserDto;
import com.coworking.form.BookingForm;
import com.coworking.service.BookingService;
import com.coworking.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final UserService userService;

    public BookingController(BookingService bookingService, UserService userService) {
        this.bookingService = bookingService;
        this.userService = userService;
    }

    @PostMapping("/create")
    public String createBooking(@Valid @ModelAttribute BookingForm bookingForm,
                                BindingResult result,
                                RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Неверные данные бронирования");
            return "redirect:/rooms";
        }

        try {
            UserDto currentUser = userService.getCurrentUser();
            bookingService.createBooking(currentUser.getId(), bookingForm.getSlotId());
            redirectAttributes.addFlashAttribute("success", "Бронирование создано!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/profile";
    }

    @PostMapping("/cancel/{bookingId}")
    public String cancelBooking(@PathVariable Long bookingId,
                                RedirectAttributes redirectAttributes) {
        try {
            UserDto currentUser = userService.getCurrentUser();
            bookingService.cancelBooking(bookingId, currentUser.getId());
            redirectAttributes.addFlashAttribute("success", "Бронирование отменено");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/profile";
    }
}