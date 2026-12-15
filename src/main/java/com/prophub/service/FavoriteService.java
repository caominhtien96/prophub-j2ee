package com.prophub.service;

import com.prophub.entity.Favorite;

import java.util.List;

public interface FavoriteService {
    boolean toggleFavorite(Long userId, Long propertyId);
    List<Favorite> findByUser(Long userId);
}
