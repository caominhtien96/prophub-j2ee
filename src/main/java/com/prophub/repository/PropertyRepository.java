package com.prophub.repository;

import com.prophub.entity.Property;
import com.prophub.enums.PropertyStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PropertyRepository extends JpaRepository<Property, Long>, JpaSpecificationExecutor<Property> {

    @Override
    @EntityGraph(attributePaths = {"category", "owner", "images"})
    Page<Property> findAll(Specification<Property> spec, Pageable pageable);

    @EntityGraph(attributePaths = {"category", "owner", "images"})
    Optional<Property> findWithDetailsById(Long id);

    @EntityGraph(attributePaths = {"category", "owner", "images"})
    List<Property> findTop6ByStatusOrderByCreatedAtDesc(PropertyStatus status);

    @EntityGraph(attributePaths = {"category", "owner", "images"})
    List<Property> findTop6ByStatusOrderByViewsCountDesc(PropertyStatus status);

    @EntityGraph(attributePaths = {"category", "owner", "images"})
    Page<Property> findByOwnerIdOrderByCreatedAtDesc(Long ownerId, Pageable pageable);

    @EntityGraph(attributePaths = {"category", "owner", "images"})
    Page<Property> findByStatusOrderByCreatedAtDesc(PropertyStatus status, Pageable pageable);

    @EntityGraph(attributePaths = {"category", "owner", "images"})
    Page<Property> findAllByOrderByCreatedAtDesc(Pageable pageable);

    @EntityGraph(attributePaths = {"category", "owner", "images"})
    List<Property> findTop50ByStatusOrderByCreatedAtDesc(PropertyStatus status);

    long countByStatus(PropertyStatus status);

    long countByCategoryId(Long categoryId);

    boolean existsBySlug(String slug);

    @Modifying
    @Query("UPDATE Property p SET p.viewsCount = p.viewsCount + 1 WHERE p.id = :id")
    void incrementViewsCount(@Param("id") Long id);

    @Query("SELECT DISTINCT p.city FROM Property p WHERE p.status = :status ORDER BY p.city ASC")
    List<String> findDistinctCitiesByStatus(@Param("status") PropertyStatus status);

    @Query("SELECT p.category.name, COUNT(p) FROM Property p GROUP BY p.category.name ORDER BY COUNT(p) DESC")
    List<Object[]> countPropertiesByCategory();

    @Query("SELECT p.status, COUNT(p) FROM Property p GROUP BY p.status")
    List<Object[]> countPropertiesByStatus();
}
