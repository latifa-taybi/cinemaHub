package org.cinemaHub.service;

import org.cinemaHub.entity.Category;
import org.cinemaHub.exceptions.CategoryNotFound;
import org.cinemaHub.repository.IRepositoryCategory;
import org.cinemaHub.service.interfaces.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService implements ICategoryService {
    @Autowired
    private IRepositoryCategory categoryRepository;

    @Override
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategorys() {
        return categoryRepository.findAll();
    }

    @Override
    public Category updateCategory(Category category) {
        Category existingCategory = categoryRepository.findById(category.getIdCategory()).orElse(null);

        if (existingCategory == null) {
            throw new CategoryNotFound("Category introuvable");
        }

        return categoryRepository.save(category);
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(()-> new CategoryNotFound("category not found"));
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
