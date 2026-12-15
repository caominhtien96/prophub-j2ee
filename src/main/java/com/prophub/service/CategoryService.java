package com.prophub.service;

import com.prophub.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> findAll();
    Category findById(Long id);
    Category create(String name);
    void delete(Long id);
}
