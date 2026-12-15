package com.prophub.controller;

import com.prophub.config.CustomUserDetails;
import com.prophub.dto.AppointmentRequest;
import com.prophub.exception.BadRequestException;
import com.prophub.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @GetMapping
    public String myAppointments(@AuthenticationPrincipal CustomUserDetails currentUser, Model model) {
        model.addAttribute("appointments", appointmentService.findByBuyer(currentUser.getId()));
        return "user/appointments";
    }

    @PostMapping("/property/{propertyId}")
    public String bookAppointment(@PathVariable Long propertyId,
                                  @AuthenticationPrincipal CustomUserDetails currentUser,
                                  @Valid @ModelAttribute("appointmentRequest") AppointmentRequest request,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    bindingResult.getFieldError() != null
                            ? bindingResult.getFieldError().getDefaultMessage()
                            : "Thông tin đặt lịch không hợp lệ.");
            return "redirect:/properties/" + propertyId;
        }
        try {
            appointmentService.create(propertyId, currentUser.getId(), request);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đặt lịch xem nhà thành công! Môi giới sẽ sớm xác nhận lịch hẹn của bạn.");
            return "redirect:/appointments";
        } catch (BadRequestException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/properties/" + propertyId;
        }
    }

    @PostMapping("/{id}/cancel")
    public String cancelAppointment(@PathVariable Long id,
                                    @AuthenticationPrincipal CustomUserDetails currentUser,
                                    RedirectAttributes redirectAttributes) {
        try {
            appointmentService.cancelByBuyer(id, currentUser.getId());
            redirectAttributes.addFlashAttribute("successMessage", "Đã hủy lịch hẹn xem nhà.");
        } catch (BadRequestException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/appointments";
    }
}
