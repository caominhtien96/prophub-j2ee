package com.prophub.service.impl;

import com.prophub.entity.Category;
import com.prophub.exception.BadRequestException;
import com.prophub.exception.ResourceNotFoundException;
import com.prophub.repository.CategoryRepository;
import com.prophub.repository.PropertyRepository;
import com.prophub.service.CategoryService;
import com.prophub.util.FormatUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final PropertyRepository propertyRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return categoryRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));
    }

    @Override
    @Transactional(readOnly = true)
    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục #" + id));
    }

    @Override
    @Transactional
    public Category create(String name) {
        if (name == null || name.isBlank()) {
            throw new BadRequestException("Tên danh mục không được để trống.");
        }
        String trimmed = name.trim();
        if (categoryRepository.existsByNameIgnoreCase(trimmed)) {
            throw new BadRequestException("Danh mục '" + trimmed + "' đã tồn tại.");
        }
        String slug = FormatUtil.toSlug(trimmed);
        if (categoryRepository.existsBySlug(slug)) {
            slug = slug + "-" + System.currentTimeMillis();
        }
        return categoryRepository.save(Category.builder().name(trimmed).slug(slug).build());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Category category = findById(id);
        if (propertyRepository.countByCategoryId(id) > 0) {
            throw new BadRequestException("Không thể xóa danh mục đang có tin bất động sản.");
        }
        categoryRepository.delete(category);
    }
}
