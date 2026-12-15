package com.prophub.repository;

import com.prophub.entity.Favorite;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    boolean existsByUserIdAndPropertyId(Long userId, Long propertyId);
    Optional<Favorite> findByUserIdAndPropertyId(Long userId, Long propertyId);

    @EntityGraph(attributePaths = {"property", "property.category", "property.images"})
    List<Favorite> findByUserIdOrderByCreatedAtDesc(Long userId);

    @Query("SELECT f.property.id FROM Favorite f WHERE f.user.id = :userId")
    Set<Long> findPropertyIdsByUserId(@Param("userId") Long userId);
}
