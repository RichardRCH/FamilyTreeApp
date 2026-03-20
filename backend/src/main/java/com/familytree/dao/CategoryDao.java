package com.familytree.dao;

import com.familytree.model.Category;

import java.util.List;

/**
 * Data-access contract for Category.
 * All DB interaction is delegated to Oracle PL/SQL package PKG_CATEGORY.
 */
public interface CategoryDao {

    /** Insert a new category; returns the generated ID. */
    Long insert(Category category);

    /** Update an existing category by ID. */
    void update(Category category);

    /** Delete a category by ID. */
    void delete(Long id);

    /** Find a single category by ID. */
    Category findById(Long id);

    /** Return all categories. */
    List<Category> findAll();
}
