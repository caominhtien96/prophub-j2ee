package com.prophub.service.impl;

import com.prophub.entity.Favorite;
import com.prophub.entity.Property;
import com.prophub.entity.User;
import com.prophub.exception.ResourceNotFoundException;
import com.prophub.repository.FavoriteRepository;
import com.prophub.repository.PropertyRepository;
import com.prophub.repository.UserRepository;
import com.prophub.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;

    @Override
    @Transactional
    public boolean toggleFavorite(Long userId, Long propertyId) {
        Optional<Favorite> existing = favoriteRepository.findByUserIdAndPropertyId(userId, propertyId);
        if (existing.isPresent()) {
            favoriteRepository.delete(existing.get());
            return false;
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng."));
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bất động sản #" + propertyId));

        favoriteRepository.save(Favorite.builder().user(user).property(property).build());
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Favorite> findByUser(Long userId) {
        return favoriteRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
}
