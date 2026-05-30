package com.coworking.controller;

import com.coworking.dto.BookingDto;
import com.coworking.dto.SlotPageDto;
import com.coworking.form.*;
import com.coworking.model.Branch;
import com.coworking.service.*;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final BranchService branchService;
    private final RoomService roomService;
    private final TimeSlotService timeSlotService;
    private final BookingService bookingService;

    public AdminController(BranchService branchService,
                           RoomService roomService,
                           TimeSlotService timeSlotService,
                           BookingService bookingService) {
        this.branchService = branchService;
        this.roomService = roomService;
        this.timeSlotService = timeSlotService;
        this.bookingService = bookingService;
    }

    @GetMapping("/bookings")
    public String getAllBookings(Model model) {
        List<BookingDto> allBookings = bookingService.getAllBookingsSorted();
        model.addAttribute("bookings", allBookings);
        return "admin/bookings";
    }

    @GetMapping("/branches")
    public String manageBranches(Model model) {
        model.addAttribute("branches", branchService.getAllBranches());
        model.addAttribute("branchForm", new BranchForm());
        model.addAttribute("branchUpdateForm", new BranchUpdateForm());
        return "admin/branches";
    }

    @PostMapping("/branches/create")
    public String createBranch(@Valid @ModelAttribute BranchForm branchForm,
                               BindingResult result,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", result.getAllErrors());
            return "redirect:/admin/branches";
        }
        branchService.createBranch(new Branch(
                branchForm.getName(),
                branchForm.getAddress(),
                branchForm.getPhone(),
                branchForm.getDescription()
        ));
        redirectAttributes.addFlashAttribute("success", "Филиал создан");
        return "redirect:/admin/branches";
    }

    @PostMapping("/branches/update")
    public String updateBranch(@Valid @ModelAttribute BranchUpdateForm branchUpdateForm,
                               BindingResult result,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", result.getAllErrors());
            return "redirect:/admin/branches";
        }
        branchService.updateBranch(
                branchUpdateForm.getId(),
                branchUpdateForm.getName(),
                branchUpdateForm.getAddress(),
                branchUpdateForm.getPhone(),
                branchUpdateForm.getDescription()
        );
        redirectAttributes.addFlashAttribute("success", "Филиал обновлён");
        return "redirect:/admin/branches";
    }

    @PostMapping("/branches/delete/{id}")
    public String deleteBranch(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            branchService.deleteBranch(id);
            redirectAttributes.addFlashAttribute("success", "Филиал удалён");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/branches";
    }

    @GetMapping("/rooms")
    public String manageRooms(Model model) {
        model.addAttribute("rooms", roomService.getAllRooms());
        model.addAttribute("branches", branchService.getAllBranches());
        model.addAttribute("roomForm", new RoomForm());
        model.addAttribute("roomUpdateForm", new RoomUpdateForm());
        return "admin/rooms";
    }

    @PostMapping("/rooms/create")
    public String createRoom(@Valid @ModelAttribute RoomForm roomForm,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", result.getAllErrors());
            return "redirect:/admin/rooms";
        }
        roomService.createRoom(
                roomForm.getName(),
                roomForm.getCapacity(),
                roomForm.getDescription(),
                roomForm.getPricePerHour().doubleValue(),
                roomForm.getBranchId()
        );
        redirectAttributes.addFlashAttribute("success", "Комната создана");
        return "redirect:/admin/rooms";
    }

    @PostMapping("/rooms/update")
    public String updateRoom(@Valid @ModelAttribute RoomUpdateForm roomUpdateForm,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", result.getAllErrors());
            return "redirect:/admin/rooms";
        }
        roomService.updateRoom(
                roomUpdateForm.getId(),
                roomUpdateForm.getName(),
                roomUpdateForm.getCapacity(),
                roomUpdateForm.getDescription(),
                roomUpdateForm.getPricePerHour().doubleValue(),
                roomUpdateForm.getBranchId()
        );
        redirectAttributes.addFlashAttribute("success", "Комната обновлена");
        return "redirect:/admin/rooms";
    }

    @PostMapping("/rooms/delete/{id}")
    public String deleteRoom(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            roomService.deleteRoom(id);
            redirectAttributes.addFlashAttribute("success", "Комната удалена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/rooms";
    }


    @GetMapping("/rooms/{roomId}/slots")
    public String manageSlots(@PathVariable Long roomId, Model model) {
        SlotPageDto page = timeSlotService.getSlotPageData(roomId);
        model.addAttribute("room", page.getRoom());
        model.addAttribute("slots", page.getSlots());
        model.addAttribute("slotForm", new SlotForm());
        model.addAttribute("slotUpdateForm", new SlotUpdateForm());
        return "admin/slots";
    }

    @PostMapping("/slots/create")
    public String createSlot(@Valid @ModelAttribute SlotForm slotForm,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", result.getAllErrors());
            return "redirect:/admin/rooms/" + slotForm.getRoomId() + "/slots";
        }
        timeSlotService.createTimeSlot(
                slotForm.getRoomId(),
                slotForm.getDate(),
                slotForm.getStartTime(),
                slotForm.getEndTime()
        );
        redirectAttributes.addFlashAttribute("success", "Слот создан");
        return "redirect:/admin/rooms/" + slotForm.getRoomId() + "/slots";
    }

    @PostMapping("/slots/update")
    public String updateSlot(@Valid @ModelAttribute SlotUpdateForm slotUpdateForm,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", result.getAllErrors());
            Long roomId = timeSlotService.getSlotByIdEntity(slotUpdateForm.getSlotId()).getRoom().getId();
            return "redirect:/admin/rooms/" + roomId + "/slots";
        }
        Long roomId = timeSlotService.updateTimeSlot(
                slotUpdateForm.getSlotId(),
                slotUpdateForm.getDate(),
                slotUpdateForm.getStartTime(),
                slotUpdateForm.getEndTime(),
                slotUpdateForm.getIsAvailable()
        );
        redirectAttributes.addFlashAttribute("success", "Слот обновлён");
        return "redirect:/admin/rooms/" + roomId + "/slots";
    }

    @PostMapping("/slots/delete/{slotId}")
    public String deleteSlot(@PathVariable Long slotId, RedirectAttributes redirectAttributes) {
        try {
            Long roomId = timeSlotService.deleteTimeSlot(slotId);
            redirectAttributes.addFlashAttribute("success", "Слот удалён");
            return "redirect:/admin/rooms/" + roomId + "/slots";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/admin/rooms";
        }
    }
}