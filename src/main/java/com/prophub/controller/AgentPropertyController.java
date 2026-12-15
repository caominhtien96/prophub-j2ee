package com.prophub.controller;

import com.prophub.config.CustomUserDetails;
import com.prophub.dto.PropertyFormRequest;
import com.prophub.entity.Property;
import com.prophub.enums.ListingType;
import com.prophub.enums.PropertyStatus;
import com.prophub.enums.Role;
import com.prophub.exception.BadRequestException;
import com.prophub.service.CategoryService;
import com.prophub.service.PropertyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/agent/properties")
@RequiredArgsConstructor
public class AgentPropertyController {

    private final PropertyService propertyService;
    private final CategoryService categoryService;

    @GetMapping
    public String myProperties(@AuthenticationPrincipal CustomUserDetails currentUser,
                               @RequestParam(defaultValue = "0") int page,
                               Model model) {
        Page<Property> properties = propertyService.findByOwner(currentUser.getId(), PageRequest.of(Math.max(page, 0), 10));
        model.addAttribute("properties", properties);
        return "agent/properties";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("propertyForm", new PropertyFormRequest());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("listingTypes", ListingType.values());
        model.addAttribute("isEdit", false);
        return "agent/property-form";
    }

    @PostMapping("/new")
    public String handleCreate(@AuthenticationPrincipal CustomUserDetails currentUser,
                               @Valid @ModelAttribute("propertyForm") PropertyFormRequest form,
                               BindingResult bindingResult,
                               @RequestParam(value = "imageFiles", required = false) List<MultipartFile> imageFiles,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("listingTypes", ListingType.values());
            model.addAttribute("isEdit", false);
            return "agent/property-form";
        }
        try {
            propertyService.create(form, imageFiles, currentUser.getId());
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đăng tin thành công! Tin của bạn đang ở trạng thái Chờ duyệt.");
            return "redirect:/agent/properties";
        } catch (BadRequestException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("listingTypes", ListingType.values());
            model.addAttribute("isEdit", false);
            return "agent/property-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id,
                           @AuthenticationPrincipal CustomUserDetails currentUser,
                           Model model) {
        Property property = propertyService.findById(id);
        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        if (!isAdmin && !property.getOwner().getId().equals(currentUser.getId())) {
            throw new com.prophub.exception.AccessDeniedBusinessException("Bạn không có quyền chỉnh sửa tin này.");
        }
        model.addAttribute("property", property);
        model.addAttribute("propertyForm", PropertyFormRequest.fromEntity(property));
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("listingTypes", ListingType.values());
        model.addAttribute("isEdit", true);
        return "agent/property-form";
    }

    @PostMapping("/{id}/edit")
    public String handleEdit(@PathVariable Long id,
                             @AuthenticationPrincipal CustomUserDetails currentUser,
                             @Valid @ModelAttribute("propertyForm") PropertyFormRequest form,
                             BindingResult bindingResult,
                             @RequestParam(value = "imageFiles", required = false) List<MultipartFile> imageFiles,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        if (bindingResult.hasErrors()) {
            model.addAttribute("property", propertyService.findById(id));
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("listingTypes", ListingType.values());
            model.addAttribute("isEdit", true);
            return "agent/property-form";
        }
        try {
            propertyService.update(id, form, imageFiles, currentUser.getId(), isAdmin);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật tin đăng thành công!");
            return "redirect:/agent/properties";
        } catch (BadRequestException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("property", propertyService.findById(id));
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("listingTypes", ListingType.values());
            model.addAttribute("isEdit", true);
            return "agent/property-form";
        }
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam PropertyStatus status,
                               @AuthenticationPrincipal CustomUserDetails currentUser,
                               RedirectAttributes redirectAttributes) {
        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        propertyService.updateOwnerStatus(id, status, currentUser.getId(), isAdmin);
        redirectAttributes.addFlashAttribute("successMessage",
                "Đã chuyển trạng thái tin đăng sang: " + status.getDisplayName());
        return "redirect:/agent/properties";
    }

    @PostMapping("/{propertyId}/images/{imageId}/delete")
    public String deleteImage(@PathVariable Long propertyId,
                              @PathVariable Long imageId,
                              @AuthenticationPrincipal CustomUserDetails currentUser,
                              RedirectAttributes redirectAttributes) {
        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        propertyService.deleteImage(propertyId, imageId, currentUser.getId(), isAdmin);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa hình ảnh.");
        return "redirect:/agent/properties/" + propertyId + "/edit";
    }

    @PostMapping("/{id}/delete")
    public String deleteProperty(@PathVariable Long id,
                                 @AuthenticationPrincipal CustomUserDetails currentUser,
                                 RedirectAttributes redirectAttributes) {
        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        propertyService.delete(id, currentUser.getId(), isAdmin);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa tin đăng.");
        return "redirect:/agent/properties";
    }
}
