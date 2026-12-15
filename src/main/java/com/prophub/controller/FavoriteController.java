package com.prophub.controller;

import com.prophub.config.CustomUserDetails;
import com.prophub.entity.Favorite;
import com.prophub.service.FavoriteService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @GetMapping
    public String myFavorites(@AuthenticationPrincipal CustomUserDetails currentUser, Model model) {
        List<Favorite> favorites = favoriteService.findByUser(currentUser.getId());
        Set<Long> favoriteIds = favorites.stream()
                .map(f -> f.getProperty().getId())
                .collect(Collectors.toSet());
        model.addAttribute("favorites", favorites);
        model.addAttribute("favoriteIds", favoriteIds);
        return "user/favorites";
    }

    @PostMapping("/toggle/{propertyId}")
    public String toggleFavorite(@PathVariable Long propertyId,
                                 @AuthenticationPrincipal CustomUserDetails currentUser,
                                 HttpServletRequest request,
                                 RedirectAttributes redirectAttributes) {
        boolean saved = favoriteService.toggleFavorite(currentUser.getId(), propertyId);
        redirectAttributes.addFlashAttribute("successMessage",
                saved ? "Đã lưu bất động sản vào danh sách yêu thích." : "Đã bỏ lưu khỏi danh sách yêu thích.");

        String referer = request.getHeader("Referer");
        if (referer != null && !referer.isBlank() && !referer.contains("/login")) {
            return "redirect:" + referer;
        }
        return "redirect:/properties/" + propertyId;
    }
}
