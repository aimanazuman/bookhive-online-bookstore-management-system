package com.bookhive.dao;

import com.bookhive.model.Category;
import java.util.List;

/**
 * CategoryDAO - Interface defining data access operations for Category entity.
 */
public interface CategoryDAO {

    boolean addCategory(Category category);
    Category getCategoryById(int categoryId);
    List<Category> getAllCategories();
    boolean updateCategory(Category category);
    boolean deleteCategory(int categoryId);
}
