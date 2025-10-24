package org.cinemaHub.mapper;

import org.cinemaHub.dto.CategoryDTO;
import org.cinemaHub.entity.Category;

public class CategoryMapper {
    public static CategoryDTO toDTO(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getIdCategory());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        dto.setFilms(category.getFilms());
        return dto;
    }

    public static Category toEntity(CategoryDTO dto) {
        Category category = new Category();
        category.setIdCategory(dto.getId());
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setFilms(dto.getFilms());
        return category;
    }
}
