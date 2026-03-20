package com.familytree.service;

import com.familytree.model.Category;

import java.util.List;

/**
 * Business-logic contract for Category operations.
 */
public interface CategoryService {

    /** Create a new category and return the assigned ID. */
    Long createCategory(Category category);

    /** Update an existing category's details. */
    void updateCategory(Category category);

    /** Remove a category. */
    void deleteCategory(Long id);

    /** Retrieve a single category by ID. */
    Category getCategoryById(Long id);

    /** Retrieve all categories. */
    List<Category> getAllCategories();
}
