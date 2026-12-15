package com.prophub.controller;

import com.prophub.config.CustomUserDetails;
import com.prophub.enums.PropertyStatus;
import com.prophub.exception.BadRequestException;
import com.prophub.service.AppointmentService;
import com.prophub.service.CategoryService;
import com.prophub.service.PropertyService;
import com.prophub.service.ReportService;
import com.prophub.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.Map;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PropertyService propertyService;
    private final UserService userService;
    private final AppointmentService appointmentService;
    private final CategoryService categoryService;
    private final ReportService reportService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Map<String, Long> byCategory = propertyService.countByCategory();
        Map<String, Long> byStatus = propertyService.countByStatusMap();

        model.addAttribute("totalProperties", propertyService.countAll());
        model.addAttribute("pendingProperties", propertyService.countByStatus(PropertyStatus.PENDING));
        model.addAttribute("totalUsers", userService.countAll());
        model.addAttribute("totalAppointments", appointmentService.countAll());
        model.addAttribute("openReports", reportService.countOpen());

        model.addAttribute("categoryLabels", new ArrayList<>(byCategory.keySet()));
        model.addAttribute("categoryCounts", new ArrayList<>(byCategory.values()));
        model.addAttribute("statusLabels", new ArrayList<>(byStatus.keySet()));
        model.addAttribute("statusCounts", new ArrayList<>(byStatus.values()));
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String listUsers(@RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("users", userService.findAll(PageRequest.of(Math.max(page, 0), 15)));
        return "admin/users";
    }

    @PostMapping("/users/{id}/toggle-enabled")
    public String toggleUserEnabled(@PathVariable Long id,
                                    @AuthenticationPrincipal CustomUserDetails currentAdmin,
                                    RedirectAttributes redirectAttributes) {
        try {
            userService.toggleEnabled(id, currentAdmin.getId());
            redirectAttributes.addFlashAttribute("successMessage", "Đã cập nhật trạng thái tài khoản #" + id);
        } catch (BadRequestException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/users";
    }

    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "admin/categories";
    }

    @PostMapping("/categories")
    public String createCategory(@RequestParam String name, RedirectAttributes redirectAttributes) {
        try {
            categoryService.create(name);
            redirectAttributes.addFlashAttribute("successMessage", "Đã thêm danh mục mới: " + name);
        } catch (BadRequestException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/categories";
    }

    @PostMapping("/categories/{id}/delete")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            categoryService.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Đã xóa danh mục.");
        } catch (BadRequestException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/categories";
    }

    @GetMapping("/reports")
    public String listReports(Model model) {
        model.addAttribute("reports", reportService.findAll());
        return "admin/reports";
    }

    @PostMapping("/reports/{id}/resolve")
    public String resolveReport(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        reportService.resolve(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã đánh dấu xử lý báo cáo #" + id);
        return "redirect:/admin/reports";
    }
}
