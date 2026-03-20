package com.familytree.service;

import com.familytree.dao.CategoryDao;
import com.familytree.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of CategoryService.
 * Orchestrates calls to CategoryDao and applies business rules.
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryDao categoryDao;

    @Override
    public Long createCategory(Category category) {
        return categoryDao.insert(category);
    }

    @Override
    public void updateCategory(Category category) {
        categoryDao.update(category);
    }

    @Override
    public void deleteCategory(Long id) {
        categoryDao.delete(id);
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryDao.findById(id);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryDao.findAll();
    }
}
