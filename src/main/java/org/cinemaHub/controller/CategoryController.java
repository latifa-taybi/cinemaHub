package org.cinemaHub.controller;

import org.cinemaHub.dto.CategoryDTO;
import org.cinemaHub.entity.Category;
import org.cinemaHub.mapper.CategoryMapper;
import org.cinemaHub.service.interfaces.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private ICategoryService categoryService;

    @GetMapping
    public List<CategoryDTO> getAllCategorys() {
        return categoryService.getAllCategorys()
                .stream()
                .map(CategoryMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public CategoryDTO getCategoryById(@PathVariable Long id) {
        return CategoryMapper.toDTO(categoryService.getCategoryById(id));
    }

    @PostMapping
    public CategoryDTO createCategory(@RequestBody CategoryDTO dto) {
        Category category = CategoryMapper.toEntity(dto);
        return CategoryMapper.toDTO(categoryService.createCategory(category));
    }

    @PutMapping
    public CategoryDTO updateCategory(@RequestBody CategoryDTO dto){
        Category category = CategoryMapper.toEntity(dto);
        return CategoryMapper.toDTO(categoryService.updateCategory(category));
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
    }
}
