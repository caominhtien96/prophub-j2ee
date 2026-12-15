package com.prophub.controller;

import com.prophub.config.CustomUserDetails;
import com.prophub.entity.Property;
import com.prophub.repository.FavoriteRepository;
import com.prophub.service.CategoryService;
import com.prophub.service.PropertyService;
import com.prophub.util.FormatUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final PropertyService propertyService;
    private final CategoryService categoryService;
    private final FavoriteRepository favoriteRepository;
    private final FormatUtil formatUtil;

    @GetMapping("/")
    public String home(@AuthenticationPrincipal CustomUserDetails currentUser, Model model) {
        List<Property> latest = propertyService.findLatestApproved();
        List<Property> featured = propertyService.findMostViewedApproved();
        List<Property> mapList = propertyService.findApprovedForMap();

        List<Map<String, Object>> mapPoints = mapList.stream()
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

        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("cities", propertyService.findApprovedCities());
        model.addAttribute("latestProperties", latest);
        model.addAttribute("featuredProperties", featured);
        model.addAttribute("mapPoints", mapPoints);
        model.addAttribute("favoriteIds", favoriteIds);
        return "public/index";
    }
}
