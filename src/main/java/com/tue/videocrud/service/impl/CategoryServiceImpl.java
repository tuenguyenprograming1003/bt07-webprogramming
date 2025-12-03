package com.tue.videocrud.service.impl;

import com.tue.videocrud.entity.Category;
import com.tue.videocrud.repository.CategoryRepository;
import com.tue.videocrud.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryRepository repo;

    @Override
    public Page<Category> searchCategories(String keyword, Pageable pageable) {
        return repo.findByCategorynameContaining(keyword, pageable);
    }

    @Override
    public List<Category> getAll() {
        return repo.findAll();
    }

    @Override
    public Category getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Category save(Category c) {
        return repo.save(c);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
