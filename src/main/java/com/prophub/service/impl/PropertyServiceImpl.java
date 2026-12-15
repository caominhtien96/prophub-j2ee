package com.prophub.service.impl;

import com.prophub.dto.PropertyFormRequest;
import com.prophub.dto.SearchCriteria;
import com.prophub.entity.Category;
import com.prophub.entity.Property;
import com.prophub.entity.PropertyImage;
import com.prophub.entity.User;
import com.prophub.enums.PropertyStatus;
import com.prophub.exception.AccessDeniedBusinessException;
import com.prophub.exception.BadRequestException;
import com.prophub.exception.ResourceNotFoundException;
import com.prophub.repository.CategoryRepository;
import com.prophub.repository.PropertyImageRepository;
import com.prophub.repository.PropertyRepository;
import com.prophub.repository.PropertySpecification;
import com.prophub.repository.UserRepository;
import com.prophub.service.EmailService;
import com.prophub.service.FileStorageService;
import com.prophub.service.PropertyService;
import com.prophub.util.FormatUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;
    private final PropertyImageRepository propertyImageRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;
    private final EmailService emailService;

    @Override
    @Transactional(readOnly = true)
    public Page<Property> searchApproved(SearchCriteria criteria, int page, int size) {
        Sort sort = resolveSort(criteria != null ? criteria.getSort() : "newest");
        Pageable pageable = PageRequest.of(Math.max(page, 0), Math.min(Math.max(size, 1), 24), sort);
        return propertyRepository.findAll(PropertySpecification.filterApproved(criteria), pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Property> findLatestApproved() {
        return propertyRepository.findTop6ByStatusOrderByCreatedAtDesc(PropertyStatus.APPROVED);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Property> findMostViewedApproved() {
        return propertyRepository.findTop6ByStatusOrderByViewsCountDesc(PropertyStatus.APPROVED);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Property> findApprovedForMap() {
        return propertyRepository.findTop50ByStatusOrderByCreatedAtDesc(PropertyStatus.APPROVED);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> findApprovedCities() {
        return propertyRepository.findDistinctCitiesByStatus(PropertyStatus.APPROVED);
    }

    @Override
    @Transactional(readOnly = true)
    public Property findById(Long id) {
        return propertyRepository.findWithDetailsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bất động sản #" + id));
    }

    @Override
    @Transactional
    public Property viewPropertyDetail(Long id, Long currentUserId, boolean isAdmin) {
        Property property = findById(id);
        boolean isOwner = currentUserId != null && property.getOwner().getId().equals(currentUserId);
        if (property.getStatus() != PropertyStatus.APPROVED && !isOwner && !isAdmin) {
            throw new ResourceNotFoundException("Tin bất động sản này hiện không khả dụng.");
        }
        if (property.getStatus() == PropertyStatus.APPROVED) {
            propertyRepository.incrementViewsCount(id);
            property.setViewsCount(property.getViewsCount() + 1);
        }
        return property;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Property> findByOwner(Long ownerId, Pageable pageable) {
        return propertyRepository.findByOwnerIdOrderByCreatedAtDesc(ownerId, pageable);
    }

    @Override
    @Transactional
    public Property create(PropertyFormRequest request, List<MultipartFile> images, Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài khoản người đăng."));
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Danh mục bất động sản không tồn tại."));

        Property property = Property.builder()
                .title(request.getTitle().trim())
                .slug(generateUniqueSlug(request.getTitle()))
                .description(request.getDescription().trim())
                .price(request.getPrice())
                .area(request.getArea())
                .bedrooms(request.getBedrooms() != null ? request.getBedrooms() : 0)
                .bathrooms(request.getBathrooms() != null ? request.getBathrooms() : 0)
                .address(request.getAddress().trim())
                .city(request.getCity().trim())
                .district(request.getDistrict().trim())
                .ward(request.getWard() != null ? request.getWard().trim() : null)
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .listingType(request.getListingType())
                .status(PropertyStatus.PENDING)
                .legalStatus(request.getLegalStatus() != null ? request.getLegalStatus().trim() : null)
                .category(category)
                .owner(owner)
                .build();

        List<String> storedUrls = fileStorageService.storeAll(images);
        for (int i = 0; i < storedUrls.size(); i++) {
            property.addImage(PropertyImage.builder()
                    .imageUrl(storedUrls.get(i))
                    .isPrimary(i == 0)
                    .build());
        }

        return propertyRepository.save(property);
    }

    @Override
    @Transactional
    public Property update(Long propertyId, PropertyFormRequest request, List<MultipartFile> newImages,
                           Long currentUserId, boolean isAdmin) {
        Property property = findById(propertyId);
        verifyOwnership(property, currentUserId, isAdmin);

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Danh mục bất động sản không tồn tại."));

        property.setTitle(request.getTitle().trim());
        property.setDescription(request.getDescription().trim());
        property.setPrice(request.getPrice());
        property.setArea(request.getArea());
        property.setBedrooms(request.getBedrooms() != null ? request.getBedrooms() : 0);
        property.setBathrooms(request.getBathrooms() != null ? request.getBathrooms() : 0);
        property.setAddress(request.getAddress().trim());
        property.setCity(request.getCity().trim());
        property.setDistrict(request.getDistrict().trim());
        property.setWard(request.getWard() != null ? request.getWard().trim() : null);
        property.setLatitude(request.getLatitude());
        property.setLongitude(request.getLongitude());
        property.setListingType(request.getListingType());
        property.setLegalStatus(request.getLegalStatus() != null ? request.getLegalStatus().trim() : null);
        property.setCategory(category);

        // If a rejected listing is edited, send it back to PENDING for re-review
        if (property.getStatus() == PropertyStatus.REJECTED) {
            property.setStatus(PropertyStatus.PENDING);
        }

        List<String> storedUrls = fileStorageService.storeAll(newImages);
        boolean hasPrimary = property.getImages().stream().anyMatch(PropertyImage::isPrimary);
        for (int i = 0; i < storedUrls.size(); i++) {
            property.addImage(PropertyImage.builder()
                    .imageUrl(storedUrls.get(i))
                    .isPrimary(!hasPrimary && i == 0)
                    .build());
        }

        return propertyRepository.save(property);
    }

    @Override
    @Transactional
    public void updateOwnerStatus(Long propertyId, PropertyStatus newStatus, Long currentUserId, boolean isAdmin) {
        Property property = findById(propertyId);
        verifyOwnership(property, currentUserId, isAdmin);

        if (newStatus != PropertyStatus.HIDDEN && newStatus != PropertyStatus.SOLD && newStatus != PropertyStatus.PENDING) {
            throw new BadRequestException("Trạng thái chuyển đổi không hợp lệ cho chủ tin đăng.");
        }
        property.setStatus(newStatus);
        propertyRepository.save(property);
    }

    @Override
    @Transactional
    public void deleteImage(Long propertyId, Long imageId, Long currentUserId, boolean isAdmin) {
        Property property = findById(propertyId);
        verifyOwnership(property, currentUserId, isAdmin);

        PropertyImage target = property.getImages().stream()
                .filter(img -> img.getId().equals(imageId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy hình ảnh #" + imageId));

        property.getImages().remove(target);
        propertyImageRepository.delete(target);
        fileStorageService.delete(target.getImageUrl());

        if (!property.getImages().isEmpty() && property.getImages().stream().noneMatch(PropertyImage::isPrimary)) {
            property.getImages().get(0).setPrimary(true);
        }
        propertyRepository.save(property);
    }

    @Override
    @Transactional
    public void delete(Long propertyId, Long currentUserId, boolean isAdmin) {
        Property property = findById(propertyId);
        verifyOwnership(property, currentUserId, isAdmin);

        for (PropertyImage img : property.getImages()) {
            fileStorageService.delete(img.getImageUrl());
        }
        propertyRepository.delete(property);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Property> findAllForAdmin(PropertyStatus status, Pageable pageable) {
        if (status != null) {
            return propertyRepository.findByStatusOrderByCreatedAtDesc(status, pageable);
        }
        return propertyRepository.findAllByOrderByCreatedAtDesc(pageable);
    }

    @Override
    @Transactional
    public void moderate(Long propertyId, PropertyStatus decision) {
        if (decision != PropertyStatus.APPROVED && decision != PropertyStatus.REJECTED) {
            throw new BadRequestException("Chỉ có thể phê duyệt (APPROVED) hoặc từ chối (REJECTED) tin đăng.");
        }
        Property property = findById(propertyId);
        property.setStatus(decision);
        propertyRepository.save(property);

        String subject = decision == PropertyStatus.APPROVED
                ? "[PropHub] Tin đăng của bạn đã được phê duyệt"
                : "[PropHub] Tin đăng của bạn bị từ chối";
        String body = String.format(
                "Xin chào %s,\n\nTin đăng \"%s\" của bạn đã được cập nhật trạng thái: %s.\n\nTrân trọng,\nĐội ngũ PropHub",
                property.getOwner().getFullName(),
                property.getTitle(),
                decision.getDisplayName()
        );
        emailService.sendSimpleEmail(property.getOwner().getEmail(), subject, body);
    }

    @Override
    @Transactional(readOnly = true)
    public long countAll() {
        return propertyRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatus(PropertyStatus status) {
        return propertyRepository.countByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Long> countByCategory() {
        Map<String, Long> result = new LinkedHashMap<>();
        for (Object[] row : propertyRepository.countPropertiesByCategory()) {
            result.put((String) row[0], ((Number) row[1]).longValue());
        }
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Long> countByStatusMap() {
        Map<String, Long> result = new LinkedHashMap<>();
        for (PropertyStatus st : PropertyStatus.values()) {
            result.put(st.getDisplayName(), 0L);
        }
        for (Object[] row : propertyRepository.countPropertiesByStatus()) {
            PropertyStatus st = (PropertyStatus) row[0];
            result.put(st.getDisplayName(), ((Number) row[1]).longValue());
        }
        return result;
    }

    private void verifyOwnership(Property property, Long currentUserId, boolean isAdmin) {
        if (!isAdmin && !property.getOwner().getId().equals(currentUserId)) {
            throw new AccessDeniedBusinessException("Bạn không có quyền thao tác trên tin đăng này.");
        }
    }

    private Sort resolveSort(String sort) {
        if (sort == null) {
            return Sort.by(Sort.Direction.DESC, "createdAt");
        }
        return switch (sort) {
            case "price_asc" -> Sort.by(Sort.Direction.ASC, "price");
            case "price_desc" -> Sort.by(Sort.Direction.DESC, "price");
            case "area_desc" -> Sort.by(Sort.Direction.DESC, "area");
            case "views" -> Sort.by(Sort.Direction.DESC, "viewsCount");
            default -> Sort.by(Sort.Direction.DESC, "createdAt");
        };
    }

    private String generateUniqueSlug(String title) {
        String base = FormatUtil.toSlug(title);
        if (base.length() > 220) {
            base = base.substring(0, 220);
        }
        String candidate = base;
        int counter = 1;
        while (propertyRepository.existsBySlug(candidate)) {
            candidate = base + "-" + (++counter);
        }
        return candidate;
    }
}
