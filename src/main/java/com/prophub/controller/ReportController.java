package com.prophub.controller;

import com.prophub.config.CustomUserDetails;
import com.prophub.dto.ReportRequest;
import com.prophub.service.ReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @PostMapping("/property/{propertyId}")
    public String submitReport(@PathVariable Long propertyId,
                               @AuthenticationPrincipal CustomUserDetails currentUser,
                               @Valid @ModelAttribute("reportRequest") ReportRequest request,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    bindingResult.getFieldError() != null
                            ? bindingResult.getFieldError().getDefaultMessage()
                            : "Nội dung báo cáo không hợp lệ.");
            return "redirect:/properties/" + propertyId;
        }
        reportService.create(propertyId, currentUser.getId(), request);
        redirectAttributes.addFlashAttribute("successMessage",
                "Cảm ơn bạn đã báo cáo! Quản trị viên sẽ kiểm tra tin đăng này sớm nhất.");
        return "redirect:/properties/" + propertyId;
    }
}
