package com.prophub.controller;

import com.prophub.config.CustomUserDetails;
import com.prophub.dto.AppointmentRequest;
import com.prophub.dto.ReportRequest;
import com.prophub.dto.SearchCriteria;
import com.prophub.entity.Property;
import com.prophub.enums.ListingType;
import com.prophub.enums.Role;
import com.prophub.repository.FavoriteRepository;
import com.prophub.service.CategoryService;
import com.prophub.service.PropertyService;
import com.prophub.util.FormatUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Controller
@RequestMapping("/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;
    private final CategoryService categoryService;
    private final FavoriteRepository favoriteRepository;
    private final FormatUtil formatUtil;

    @GetMapping
    public String searchProperties(@ModelAttribute("criteria") SearchCriteria criteria,
                                   @RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "9") int size,
                                   @AuthenticationPrincipal CustomUserDetails currentUser,
                                   Model model) {
        Page<Property> results = propertyService.searchApproved(criteria, page, size);

        List<Map<String, Object>> mapPoints = results.getContent().stream()
                .filter(p -> p.getLatitude() != null && p.getLongitude() != null)
                .map(p -> Map.<String, Object>of(
                        "id", p.getId(),
                        "title", p.getTitle(),
                        "price", formatUtil.formatPrice(p.getPrice(), p.getListingType()),
                        "address", p.getDistrict() + ", " + p.getCity(),
                        "lat", p.getLatitude(),
                        "lng", p.getLongitude(),
                        "image", p.getPrimaryImageUrl()
                ))
                .toList();

        Set<Long> favoriteIds = currentUser != null
                ? favoriteRepository.findPropertyIdsByUserId(currentUser.getId())
                : Collections.emptySet();

        model.addAttribute("properties", results);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("cities", propertyService.findApprovedCities());
        model.addAttribute("listingTypes", ListingType.values());
        model.addAttribute("mapPoints", mapPoints);
        model.addAttribute("favoriteIds", favoriteIds);
        return "public/properties";
    }

    @GetMapping("/{id}")
    public String propertyDetail(@PathVariable Long id,
                                 @AuthenticationPrincipal CustomUserDetails currentUser,
                                 Model model) {
        Long userId = currentUser != null ? currentUser.getId() : null;
        boolean isAdmin = currentUser != null && currentUser.getRole() == Role.ADMIN;
        Property property = propertyService.viewPropertyDetail(id, userId, isAdmin);

        boolean isFavorited = userId != null && favoriteRepository.existsByUserIdAndPropertyId(userId, id);

        model.addAttribute("property", property);
        model.addAttribute("isFavorited", isFavorited);
        if (!model.containsAttribute("appointmentRequest")) {
            model.addAttribute("appointmentRequest", new AppointmentRequest());
        }
        if (!model.containsAttribute("reportRequest")) {
            model.addAttribute("reportRequest", new ReportRequest());
        }
        return "public/property-detail";
    }
}
