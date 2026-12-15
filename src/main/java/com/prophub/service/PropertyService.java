package com.prophub.service;

import com.prophub.dto.PropertyFormRequest;
import com.prophub.dto.SearchCriteria;
import com.prophub.entity.Property;
import com.prophub.enums.PropertyStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface PropertyService {
    Page<Property> searchApproved(SearchCriteria criteria, int page, int size);
    List<Property> findLatestApproved();
    List<Property> findMostViewedApproved();
    List<Property> findApprovedForMap();
    List<String> findApprovedCities();

    Property findById(Long id);
    Property viewPropertyDetail(Long id, Long currentUserId, boolean isAdmin);

    Page<Property> findByOwner(Long ownerId, Pageable pageable);
    Property create(PropertyFormRequest request, List<MultipartFile> images, Long ownerId);
    Property update(Long propertyId, PropertyFormRequest request, List<MultipartFile> newImages, Long currentUserId, boolean isAdmin);
    void updateOwnerStatus(Long propertyId, PropertyStatus newStatus, Long currentUserId, boolean isAdmin);
    void deleteImage(Long propertyId, Long imageId, Long currentUserId, boolean isAdmin);
    void delete(Long propertyId, Long currentUserId, boolean isAdmin);

    Page<Property> findAllForAdmin(PropertyStatus status, Pageable pageable);
    void moderate(Long propertyId, PropertyStatus decision);

    long countAll();
    long countByStatus(PropertyStatus status);
    Map<String, Long> countByCategory();
    Map<String, Long> countByStatusMap();
}
