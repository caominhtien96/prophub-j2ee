package com.prophub.controller;

import com.prophub.config.CustomUserDetails;
import com.prophub.enums.AppointmentStatus;
import com.prophub.enums.Role;
import com.prophub.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/agent/appointments")
@RequiredArgsConstructor
public class AgentAppointmentController {

    private final AppointmentService appointmentService;

    @GetMapping
    public String receivedAppointments(@AuthenticationPrincipal CustomUserDetails currentUser, Model model) {
        model.addAttribute("appointments", appointmentService.findByPropertyOwner(currentUser.getId()));
        return "agent/appointments";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam AppointmentStatus status,
                               @AuthenticationPrincipal CustomUserDetails currentUser,
                               RedirectAttributes redirectAttributes) {
        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        appointmentService.updateStatusByOwner(id, status, currentUser.getId(), isAdmin);
        redirectAttributes.addFlashAttribute("successMessage",
                "Đã cập nhật lịch hẹn sang trạng thái: " + status.getDisplayName());
        return "redirect:/agent/appointments";
    }
}
