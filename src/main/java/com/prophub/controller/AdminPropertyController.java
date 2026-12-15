package com.prophub.controller;

import com.prophub.entity.Property;
import com.prophub.enums.PropertyStatus;
import com.prophub.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/properties")
@RequiredArgsConstructor
public class AdminPropertyController {

    private final PropertyService propertyService;

    @GetMapping
    public String listProperties(@RequestParam(required = false) PropertyStatus status,
                                 @RequestParam(defaultValue = "0") int page,
                                 Model model) {
        Page<Property> properties = propertyService.findAllForAdmin(status, PageRequest.of(Math.max(page, 0), 12));
        model.addAttribute("properties", properties);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("statuses", PropertyStatus.values());
        model.addAttribute("pendingCount", propertyService.countByStatus(PropertyStatus.PENDING));
        return "admin/properties";
    }

    @PostMapping("/{id}/approve")
    public String approve(@PathVariable Long id,
                          @RequestParam(required = false) PropertyStatus status,
                          RedirectAttributes redirectAttributes) {
        propertyService.moderate(id, PropertyStatus.APPROVED);
        redirectAttributes.addFlashAttribute("successMessage", "Đã phê duyệt tin đăng #" + id);
        return status != null ? "redirect:/admin/properties?status=" + status : "redirect:/admin/properties";
    }

    @PostMapping("/{id}/reject")
    public String reject(@PathVariable Long id,
                         @RequestParam(required = false) PropertyStatus status,
                         RedirectAttributes redirectAttributes) {
        propertyService.moderate(id, PropertyStatus.REJECTED);
        redirectAttributes.addFlashAttribute("successMessage", "Đã từ chối tin đăng #" + id);
        return status != null ? "redirect:/admin/properties?status=" + status : "redirect:/admin/properties";
    }
}
