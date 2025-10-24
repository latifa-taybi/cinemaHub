package org.cinemaHub.service.interfaces;


import org.cinemaHub.entity.Category;

import java.util.List;

public interface ICategoryService {
    Category createCategory(Category category);
    List<Category> getAllCategorys();
    Category updateCategory(Category category);
    Category getCategoryById(Long id);
    void deleteCategory(Long id);

}