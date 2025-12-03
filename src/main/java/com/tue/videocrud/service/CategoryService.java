package com.tue.videocrud.service;

import com.tue.videocrud.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {
    Page<Category> searchCategories(String keyword, Pageable pageable);
    List<Category> getAll();
    Category getById(Long id);
    Category save(Category c);
    void delete(Long id);
}

