package com.devicentr.model.category;

import org.springframework.stereotype.Component;

@Component
public class CategoryDTOMapper {

    public CategoryDTO toDTO(Category category) {
        return new CategoryDTO(category.getName());
    }

    public Category toEntity(CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setName(categoryDTO.name());

        return category;
    }
}
